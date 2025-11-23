<template>
  <view class="content">
    <navbar back :title="'地址管理'" @onBack="goBack"></navbar>
    <view class="listbox">
      <view class="list" v-for="(item, index) in list" @click="back(item)">
        <view class="listtop">
          <image :src="$imgUrl + 'dz.png'" mode="scaleToFill" />
          <view class="detail">
            <view>{{
              item.province + " " + item.city + " " + item.district + " " + item.address
            }}</view>
            <view>{{ item.name }} {{ item.phone }}</view>
          </view>
        </view>
        <view class="cz">
          <view @click.stop="tplink(item)"
            ><u-icon name="edit-pen-fill" color="#999" size="18"></u-icon
            ><text>编辑</text></view
          >
          <view @click.stop="del(item)"
            ><u-icon name="close-circle-fill" color="#999" size="18"></u-icon
            ><text>删除</text></view
          >
        </view>
      </view>
      <view style="width: 100%; margin-top: 100rpx" v-if="!list.length">
        <u-empty mode="list" text="暂无数据"> </u-empty>
      </view>
    </view>
    <view class="bottombtn" @click="tplink()"> 新增新地址 </view>
  </view>
</template>
<script>
export default {
  data() {
    return {
      IMG_URL: this.IMG_URL + "index/",
      pageNum: 1,
      pageSize: 10,
      list: [],
      type: "",
    };
  },
  onLoad(opction) {
    // 初始化只执行一次
    if (opction.type) {
      this.type = opction.type;
    }
  },
  onShow() {
    this.init();
  },
  methods: {
    // 函数
    back(item) {
      if (this.type) {
        uni.$emit("address", item);
        uni.navigateBack({
          delta: 1,
        });
      }
    },
    del(item) {
      let obj = JSON.parse(JSON.stringify(this.$api.user.addressDELETE));
      obj.url = obj.url + "/" + item.id;
      this.$http(obj).then((res1) => {
        this.pageNum = 1;
        this.list = [];
        if (res1.code == 200) {
          this.$toast("删除成功");
          this.init();
        }
      });
    },
    init() {
      this.$http(this.$api.user.addresslist, {
        pageNum: this.pageNum,
        pageSize: this.pageSize,
      }).then((res1) => {
        console.log(res1);
        this.list = res1.data.rows;
      });
    },
    goBack() {
      uni.navigateBack({
        delta: 1,
      });
    },
    tplink(item) {
      if (item) {
        uni.setStorageSync("address", item);
        uni.navigateTo({
          url: "/user/addAddress1?id=" + item.id + "&title=编辑地址",
        });
      } else {
        uni.navigateTo({
          url: "/user/addAddress1",
        });
      }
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

    .list {
      background: #fff;
      padding: 24rpx;
      box-sizing: border-box;
      border-radius: 12rpx;

      .listtop {
        display: flex;
        align-items: center;
        padding: 24rpx 0;
        border-bottom: 2rpx solid #f2f2f2;
        margin-bottom: 24rpx;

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
