<template>
  <div>

    <div class="card" style="margin-bottom: 5px;">
      <el-input v-model="data.goodsName" style="width: 300px; margin-right: 10px" placeholder="请输入名称查询"></el-input>
      <el-button type="primary" @click="load">查询</el-button>
      <el-button type="info" style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <div style="margin-bottom: 10px">
        <el-button type="primary" @click="handleAdd">新增</el-button>
      </div>
      <el-table  :data="data.tableData" stripe>
        <el-table-column prop="goodsName" label="商品"></el-table-column>
        <el-table-column prop="place" label="产地"></el-table-column>
        <el-table-column prop="time" label="生产日期"></el-table-column>
        <el-table-column prop="quality" label="检测质量"></el-table-column>


        <el-table-column label="操作" align="center" width="160">
          <template #default="scope">
            <el-button type="primary" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="danger" @click="handleDelete(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="card">
      <el-pagination @current-change="load" background layout="total,prev, pager, next"
                     v-model:page-size="data.pageSize" v-model:current-page="data.pageNum"
                     :total="data.total"/>
    </div>

    <el-dialog title="商品溯源信息" width="30%" v-model="data.formVisible" :close-on-click-modal="false" destroy-on-close>
      <el-form ref="formRef":model="data.form" :rules="data.rules" label-width="80px" style="padding-right: 30px; padding-top:20px">

        <el-form-item label="商品" prop="goodsId">
          <el-select style="width: 300px; margin-right: 10px" v-model="data.form.goodsId" placeholder="请选择加入溯源信息的商品">
            <el-option v-for="item in data.goodsList" :key="item.id" :label="item.name" :value="item.id"/>
          </el-select>
        </el-form-item>
        <el-form-item prop="place" label="产地">
          <el-input v-model="data.form.place" placeholder="请输入产地"></el-input>
        </el-form-item>
        <el-form-item prop="time" label="生产日期">
          <el-date-picker style="width: 100%" v-model="data.form.time" type="date" placeholder="日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item prop="quality" label="检测质量">
          <el-input v-model="data.form.quality" placeholder="请输入检测质量"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
      <span class="dialog-footer">
        <el-button @click="data.formVisible = false">取 消</el-button>
        <el-button type="primary" @click="save">保 存</el-button>
      </span>
      </template>
    </el-dialog>

  </div>
</template>

<script setup>
import request from "@/utils/request";
import {reactive,ref} from "vue";
import {ElMessageBox, ElMessage} from "element-plus";

const formRef = ref()

const data = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0,
  formVisible: false,
  form: {},
  tableData: [],
  goodsList: [],
  goodsName: null,
  rules: {
    goodsId: [
      { required: true, message: '请选择商品', trigger: 'change' }
    ],
    place: [
      { required: true, message: '请输入产地', trigger: 'blur' }
    ],
    time: [
      { required: true, message: '请选择生产日期', trigger: 'blur' }
    ],
    quality: [
      { required: true, message: '请输入检测质量', trigger: 'blur' }
    ]
  }
})


request.get('/goods/selectAll').then(res =>{
  data.goodsList = res.data
})

// 分页查询
const load = () => {
  request.get('/goodsDetail/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      goodsName: data.goodsName
    }
  }).then(res => {
    data.tableData = res.data?.list
    data.total = res.data?.total
  })
}
load()

// 新增
const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}

// 编辑
const handleEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

// 新增保存
const add = () => {
  request.post('/goodsDetail/add', data.form).then(res => {
    if (res.code === '200') {
      load()
      ElMessage.success('操作成功')
      data.formVisible = false
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 编辑保存
const update = () => {
  request.put('/goodsDetail/update', data.form).then(res => {
    if (res.code === '200') {
      load()
      ElMessage.success('操作成功')
      data.formVisible = false
    } else {
      ElMessage.error(res.msg)
    }
  })
}

// 弹窗保存
const save = () => {
  formRef.value.validate(valid => {
    if(valid){
      // data.form有id就是更新，没有就是新增
      data.form.id ? update() : add()
    }
  })
}

// 删除
const handleDelete = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗?', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/goodsDetail/delete/' + id).then(res => {
      if (res.code === '200') {
        load()
        ElMessage.success('操作成功')
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {})
}

// 重置
const reset = () => {
  data.goodsName = null
  load()
}
</script>
