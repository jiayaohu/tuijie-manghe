<template>
  <view class="content">
    <navbar
      class="nav"
      back
      :title="'我的礼物'"
      @onBack="goBack"
      :background="'transparent'"
    ></navbar>
    <view class="detail">
      <image class="titleimg" :src="$imgRoute + detail.img" mode="scaleToFill" />
      <view class="detailIN">
        <view class="name">{{ detail.giftName }}</view>
        <view>¥{{ detail.price }}</view>
      </view>
      <view class="detailIN">
        <view class="list flex justify-between">
          <text style="color: #999">领取时间</text>
          <text>{{ detail.createdAt }}</text>
        </view>
        <view class="list flex justify-between">
          <text>收货信息</text>
          <text style="display: inline-block; flex: 1"
            >{{ detail.userAddress }}<br />
            {{ detail.userName }} {{ detail.userPhone }}</text
          >
        </view>
        <view class="list flex justify-between" v-if="detail.courierTime">
          <text>发货时间</text>
          <text>{{ detail.courierTime }}</text>
        </view>
        <view class="list flex justify-between" v-if="detail.courierNum">
          <text>发货单号</text>
          <text>{{ detail.courierNum }}</text>
        </view>
      </view>
    </view>
  </view>
</template>
<script>
export default {
  data() {
    return {
      IMG_URL: this.IMG_URL + "index/",
      detail: {},
    };
  },
  onLoad(opction) {
    // 初始化只执行一次
    console.log(opction);
    let obj = JSON.parse(JSON.stringify(this.$api.user.usergiftdetail));
    obj.url = obj.url + "/" + opction.id;
    this.$http(obj).then((res1) => {
      console.log(res1);
      this.detail = res1.data;
    });
  },
  methods: {
    // 函数
    goBack() {
      uni.navigateBack({
        delta: 1,
      });
    },
    tplink(item) {
      uni.navigateTo({
        url: "/user/GiftDetails",
      });
    },
  },
};
</script>
<style scoped lang="scss">
.content {
  background: #f6f7f8;
  min-height: 100vh;

  .nav {
    position: fixed;
    top: 0;
    width: 100vw;
  }

  .detail {
    image {
      width: 100%;
      height: 562rpx;
    }

    .detailIN {
      background: #fff;
      margin: 24rpx;
      border-radius: 24rpx;
      padding: 24rpx;
      box-sizing: border-box;

      .name {
        font-size: 30rpx;
        font-family: PingFang SC, PingFang SC-Medium;
        font-weight: 700;
        text-align: left;
        color: #333333;
        height: 84rpx;
        // 两行溢出隐藏
        overflow: hidden;
        text-overflow: ellipsis;
        -webkit-line-clamp: 2;
        -webkit-box-orient: vertical;
      }

      .list {
        font-size: 28rpx;
        font-family: PingFang SC, PingFang SC-Regular;
        font-weight: 400;
        text-align: right;
        color: #999999;
        align-items: center;
        margin: 15rpx 0;

        text:nth-child(2) {
          max-width: 450rpx;
          font-size: 28rpx;
          font-family: PingFang SC, PingFang SC-Regular;
          font-weight: 400;
          text-align: right;
          color: #333333;
        }
      }
    }
  }
}
</style>
