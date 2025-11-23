<template>
  <el-select v-bind="$attrs" v-on="$listeners">
    <el-option v-for="item in options"
               :value="item.value"
               :label="item.label"
               :key="item.value"
    />
  </el-select>
</template>

<script>
import request from '@/utils/request'

export default {
  name: "SqSelect",
  data() {
    return {
      options: []
    }
  },
  props: {
    url: String,
    labelName: String,
    valueName: String
  },
  created() {
    this.opByUrl();
  },
  watch: {
    url: function (val) {
      this.opByUrl();
    }
  },
  methods: {
    opByUrl() {
      if (this.url) {
        // 清空下拉项
        this.options = [];

        // 请求参数为空时，清除绑定值
        if (this.url.endsWith('=')) {
          if (this.$attrs.value) {
            this.$emit('input', '')
          }
          return;
        }

        // 请求后端接口
        request({
          url: this.url,
          method: 'get'
        }).then(({code, data, msg}) => {
          // 请求失败
          if (code !== 200) {
            console.log(msg)
            return;
          }

          let values = [];

          // 设置options
          this.options = data.map(item => {
            values.push(item[this.valueName])
            return {
              label: item[this.labelName || 'dictLabel'],
              value: item[this.valueName || 'dictValue']
            }
          })

          // 设置选中值Array.isArray(this.$attrs.value)
          if (this.$attrs.hasOwnProperty('multiple')) {
            // 多选
            let selectedValues = this.$attrs.value.filter(item => values.indexOf(item) !== -1)
            this.$emit('input', selectedValues);
          } else {
            // 单选
            if (values.indexOf(this.$attrs.value) == -1) {
              this.$emit('input', '');
            }
          }
        });
      }
    }
  }
}
</script>
