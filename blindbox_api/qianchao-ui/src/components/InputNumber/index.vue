<template>
  <el-input
    ref="number-input"
    v-bind="$attrs"
    v-on="$listeners"
    @blur="change"
    v-on:keyup="keyup"
    :class="hasBorder?'':'borderNone'"
    onkeyup="value=value.replace(/[\D]/g,'')"
  />
</template>
<script>
export default {
  // 封装好后使用的组件名
  name: "InputNumber",
  props: {
    min: Number,
    max: Number,
    hasBorder: {type: Boolean, default: true}
  },
  created() {
  },
  methods: {
    keyup(val1, val2) {
      console.log(val1)
      console.log(val2)
    },
    change({target}) {
      // console.log(this.$attrs.value)
      /*if (this.max && target.value > this.max) {
        this.$emit('input', this.max);
        return;
      }
      if (this.min != undefined && target.value < this.min) {
        this.$emit('input', this.min);
        return;
      }
      this.$emit(target.value.replace(/^0+/g,''))*/
    }
  },
  watch: {
    '$attrs.value': function (val, oldVal) {

    },
  }
}
</script>

<style scoped>
.borderNone /deep/ .el-input__inner {
  border: none;
}
</style>
