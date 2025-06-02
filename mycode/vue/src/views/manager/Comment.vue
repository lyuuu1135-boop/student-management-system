<template>
  <div class="tabble_ground">
    <div class="moudle_name">评论管理</div>
    <div class="input_button">
      <div class="input_box">
        <el-input placeholder="请输入新闻标题查询" size="small"  v-model="search.title" class="input_left"><i slot="suffix" class="el-input__icon el-icon-search"></i></el-input>
        <el-button type="success" size="small" style="border-radius: 1px;width: 100px;text-align: center" @click="load">查询</el-button>
      </div>
    </div>
    <el-table :data="tableData" border style="width: 100%" :fit="true" stripe :cell-style="{ textAlign: 'center' }" :header-cell-style="{ textAlign: 'center' }">
      <el-table-column prop="id" label="评论ID"></el-table-column>
      <el-table-column prop="title" label="新闻标题"></el-table-column>
      <el-table-column prop="userName" label="评论人"></el-table-column>
      <el-table-column prop="content" label="评论内容"></el-table-column>
      <el-table-column prop="time" label="评论时间"></el-table-column>
      <el-table-column fixed="right" label="操作" v-if="user.role === 1">
        <template slot-scope="scope">
          <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.id)" style="margin-left: 10px">
            <el-button size="small" type="text" slot="reference" >删除</el-button>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
    <div class="block" style="text-align: right;margin-top: 50px">
      <el-pagination
          background
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-size="5"
          layout="total, prev, pager, next"
          :total="total">
      </el-pagination>

    </div>

  </div>
</template>
<script>
import request from "@/utils/request";
export default {
  created() {
    this.load();
  },
  // 方法
  methods: {
    //  当点击页码时，当前页码数赋值给data变量pageNum
    handleCurrentChange(pageNum) {
      this.pageNum = pageNum;
      this.load();
    },

    // 分页加载表格数据
    load() {
      request.post("/comment/page?pageNum=" + this.pageNum, this.search).then(res => {
        if (res.code === '0') {
          this.tableData = res.data.list;
          this.total = res.data.total;
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

    del(id) {
      request.delete("/comment/" + id).then(res => {
        if (res.code === '0') {
          this.$notify.success('删除成功');
          this.load();
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

  },

  data() {
    return {
      // 定义User对象，从缓存里取值
      user: JSON.parse(localStorage.getItem("user") || {}),
      input: '',
      pageNum: 1,
      total: 0,
      search: {},
      tableData: [],
      form: {}
    }
  }
}
</script>