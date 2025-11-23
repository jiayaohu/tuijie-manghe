<template>
  <view class="content">
    <navbar back :title="'我的礼物'" @onBack="goBack"></navbar>
    <view class="listbox">
      <view v-for="(item, index) in list" @click="tplink(item)">
        {{ item.giftName }}
      </view>
      <view style="width: 100%; margin-top: 100rpx" v-if="!list.length">
        <u-empty mode="list" text="暂无数据"> </u-empty>
      </view>
    </view>
  </view>
</template>
<script>
export default {
  data() {
    return {
      IMG_URL: this.IMG_URL + "index/",
      pageNum: 1,
      pageSize: 30,
      list: [],
    };
  },
  onLoad() {
    // 初始化只执行一次
    this.init();
  },
  onReachBottom() {
    // 上拉加载
    this.pageNum++;
    this.init();
  },
  methods: {
    // 函数
    init() {
      //
      this.$http(this.$api.user.usergift, {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
      }).then((res1) => {
        console.log(res1);
        if (this.pageNum == 1) {
          this.list = res1.data.rows;
        }
        if (this.pageNum > 1) {
          this.list = this.list.concat(res1.data.rows);
        }
      });
    },
    goBack() {
      uni.navigateBack({
        delta: 1,
      });
    },
    tplink(item) {
      uni.navigateTo({
        url: "/user/GiftDetails?id=" + item.id,
      });
    },
  },
};
</script>
<style scoped lang="scss">
.content {
  background: #f6f7f8;
  min-height: 100vh;

  .listbox {
    padding: 24rpx;

    view {
      background: #fff;
      border-radius: 12rpx;
      padding: 24rpx;
      box-sizing: border-box;
      border-bottom: 2rpx solid #f4f4f4;
    }
  }
}
</style>
