<template>
  <view class="content">
    <navbar back :title="'领取礼品'" @onBack="goBack"></navbar>
    <view class="listbox">
      <view
        class="list_in"
        v-for="(item, index) in list"
        :class="active == index && 'active'"
        @click="active = index"
      >
        <image class="titleimg" :src="$imgRoute + item.img" mode="scaleToFill" />
        <view class="detail">
          <view class="title">{{ item.name }}</view>
          <view class="bottom">
            <text>¥{{ item.price }}</text>
            <view class="flex"
              >娃娃剩余：<b style="color: #eb592b">{{ item.inventory }}</b></view
            >
          </view>
        </view>
      </view>
      <view style="width: 100%; margin-top: 100rpx" v-if="!list.length">
        <u-empty mode="order" text="暂无数据"> </u-empty>
      </view>
    </view>
    <view class="bottombtn" @click="show = true"> 立即领取 </view>
    <u-popup
      :show="show"
      @close="show = false"
      @open="open"
      mode="center"
      closeable
      round="12"
    >
      <view class="shop">
        <view class="title">收货地址</view>
        <view class="list" @click="tplink(item)">
          <view class="listtop" v-if="address.id">
            <image :src="$imgUrl + 'dz.png'" mode="scaleToFill" />
            <view class="detail">
              <view>{{
                address.province +
                " " +
                address.city +
                " " +
                address.district +
                " " +
                address.address
              }}</view>
              <view>{{ address.name }} {{ address.phone }}</view>
            </view>
          </view>
          <view v-else class="listtop">暂无默认收货地址</view>
          <view><u-icon name="arrow-right" color="#999" size="18"></u-icon></view>
        </view>
        <view class="btnsubmit" @click="submit()"> 确认 </view>
      </view>
    </u-popup>
  </view>
</template>
<script>
export default {
  data() {
    return {
      show: false,
      IMG_URL: this.IMG_URL + "index/",
      title: "添加地址",
      list: ["", "", ""],
      cityarr: "",
      active: 0,
      pageNum: 1,
      pageSize: 10,
      list: [],
      time: null,
      address: { id: "" },
    };
  },
  onLoad() {
    // 初始化只执行一次
    this.initaddress();
  },
  onShow() {
    uni.$on("address", (res) => {
      this.address = res;
    });

    this.pageNum = 1;
    this.list = [];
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
      // /api/gift/list
      this.$http(this.$api.user.giftlist, {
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
    submit() {
      //
      if (this.time) return this.$toast("请勿重复点击");
      this.time = this.$http(this.$api.user.goftlqGift, {
        giftId: this.list[this.active].id,
        userName: this.address.name,
        userPhone: this.address.phone,
        userAddress:
          this.address.province +
          this.address.city +
          this.address.district +
          this.address.address,
      }).then((res1) => {
        console.log(res1);
        if (res1.code == 200) {
          this.time = null;
          this.show = false;
          this.$toast("领取成功");
          setTimeout(() => {
            uni.redirectTo({
              url: "/user/my/my",
            });
          }, 1000);
        } else {
          this.$toast(res1.msg);
        }
      });
    },
    goBack() {
      uni.navigateBack({
        delta: 1,
      });
    },
    initaddress() {
      this.$http(this.$api.user.addresslist, {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        isDefault: 1,
      }).then((res1) => {
        console.log(res1);
        this.address = res1.data.rows[0] ? res1.data.rows[0] : { id: "" };
      });
    },
    tplink(item) {
      uni.navigateTo({
        url: "/user/myaddress?type=1",
      });
    },
    resgclick(ele) {
      this.pageNum = 1;
      this.list = [];
      let province_id = ele[0].code + "0000000000";
      let city_id = ele[1].code + "00000000";
      let area_id = ele[2].code + "000000";
      // this.arrcity = [province_id, city_id, area_id]
      this.cityarr = ele[0].name + " " + ele[2].name + " " + ele[3].name;
      // this.initlistcity(province_id, city_id, area_id)
      // this.initshop()
    },
  },
};
</script>
<style scoped lang="scss">
.content {
  background: #f6f7f8;
  min-height: 100vh;

  .btnsubmit {
    width: 308rpx;
    height: 82rpx;
    background: linear-gradient(270deg, #eb592b, #f09072);
    border-radius: 42rpx;
    text-align: center;
    line-height: 82rpx;
    color: #fff;
    margin: 0 auto;
    position: absolute;
    bottom: 24rpx;
    left: 50%;
    transform: translateX(-50%);
  }

  .listbox {
    margin: 12rpx;
    box-sizing: border-box;
    display: flex;
    justify-content: space-between;
    flex-wrap: wrap;

    .list_in {
      overflow: hidden;
      width: 340rpx;
      background: #fff;
      border-radius: 12rpx;
      margin-bottom: 24rpx;
      border: 4rpx solid #fff;

      .detail {
        padding: 0 24rpx;
        box-sizing: border-box;

        .title {
          width: 292rpx;
          height: 84rpx;
          // 两行溢出隐藏
          display: -webkit-box;
          -webkit-box-orient: vertical;
          -webkit-line-clamp: 2;
          overflow: hidden;
          margin-bottom: 24rpx;
        }

        .bottom {
          display: flex;
          justify-content: space-between;
          align-items: center;

          text {
            font-size: 30rpx;
            font-family: DIN Alternate, DIN Alternate-Bold;
            font-weight: 700;
            text-decoration: line-through;
            text-align: left;
            color: #999999;
          }

          view {
            font-size: 22rpx;
            font-family: PingFang SC, PingFang SC-Regular;
            font-weight: 400;
            text-align: right;
            color: #999999;
          }
        }
      }

      .titleimg {
        width: 100%;
        height: 240rpx;
      }
    }
    .active {
      border: 4rpx solid #eb592b;
    }
  }

  .shop {
    width: 578rpx;
    height: 412rpx;
    background: linear-gradient(180deg, #ffcfbf 0%, #ffffff 25%);
    border-radius: 16rpx;

    .title {
      font-size: 30rpx;
      font-family: PingFang SC, PingFang SC-Medium;
      font-weight: 500;
      text-align: left;
      color: #333333;
      margin-bottom: 30rpx;
      text-align: center;
      padding-top: 50rpx;
    }

    .list {
      background: #fff;
      padding: 24rpx;
      box-sizing: border-box;
      border-radius: 12rpx;
      display: flex;
      align-items: center;
      justify-content: space-between;

      .listtop {
        display: flex;
        align-items: center;
        padding: 24rpx 0;

        .detail {
          view:nth-child(1) {
            font-size: 26rpx;
            font-family: PingFang SC, PingFang SC-Medium;
            font-weight: 700;
            text-align: left;
            color: #333333;
            margin-bottom: 16rpx;
          }

          view:nth-child(2) {
            font-size: 26rpx;
            font-family: PingFang SC, PingFang SC-Regular;
            font-weight: 400;
            text-align: left;
            color: #666666;
          }
        }
      }

      .cz {
        display: flex;
        justify-content: flex-end;

        view {
          display: flex;
          font-size: 26rpx;
          font-family: PingFang SC, PingFang SC-Regular;
          font-weight: 400;
          text-align: left;
          color: #666666;
          margin-left: 24rpx;
          align-items: center;

          text {
            margin-left: 5rpx;
          }
        }
      }

      image {
        width: 54rpx;
        height: 54rpx;
        margin-right: 24rpx;
      }
    }
  }

  .bottombtn {
    width: 702rpx;
    height: 90rpx;
    background: linear-gradient(270deg, #eb592b, #f09072);
    border-radius: 46rpx;
    text-align: center;
    line-height: 90rpx;
    color: #fff;
    position: fixed;
    bottom: 24rpx;
    left: 50%;
    transform: translateX(-50%);
  }
}
</style>
