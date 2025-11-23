<template>
  <view class="content">
    <navbar back :title="title" @onBack="goBack"> </navbar>
    <view class="listbox">
      <view
        ><text>姓名 </text><input type="text" v-model="name" placeholder="请输入" />
      </view>
      <view>
        <text>手机号 </text><input type="text" v-model="phone" placeholder="请输入" />
      </view>
      <view>
        <text>地址 </text><qc-region :arr="cityarr" @region="resgclick" :color="'#000'" />
      </view>
      <view>
        <text>具体地址 </text><input type="text" v-model="address" placeholder="请输入" />
      </view>
      <view>
        <text>是否默认 </text><u-switch v-model="value" @change="change"></u-switch>
      </view>
    </view>
    <view class="bottombtn" @click="submit()"> 确定 </view>
  </view>
</template>
<script>
export default {
  data() {
    return {
      name: "",
      phone: "",
      address: "",
      IMG_URL: this.IMG_URL + "index/",
      title: "添加地址",
      list: ["", "", ""],
      cityarr: "",
      province: "",
      city: "",
      district: "",
      id: "",
      value: false,
    };
  },
  onLoad(opcitn) {
    // 初始化只执行一次
    console.log(opcitn);
    if (opcitn.id) {
      this.id = opcitn.id;
      this.title = "编辑地址";
      let address = uni.getStorageSync("address");
      this.province = address.province;
      this.city = address.city;
      this.district = address.district;
      this.cityarr = address.province + " " + address.city + " " + address.district;
      this.name = address.name;
      this.phone = address.phone;
      this.address = address.address;
      this.value = address.isDefault == 1 ? true : false;
    }
  },
  methods: {
    // 函数
    goBack() {
      uni.navigateBack({
        delta: 1,
      });
    },
    resgclick(ele) {
      this.pageNum = 1;
      this.list = [];
      let province_id = ele[0].code + "0000000000";
      let city_id = ele[1].code + "00000000";
      let area_id = ele[2].code + "000000";
      // this.arrcity = [province_id, city_id, area_id]
      this.province = ele[0].name;
      this.city = ele[1].name;
      this.district = ele[2].name;

      this.cityarr = ele[0].name + " " + ele[1].name + " " + ele[2].name;
      // this.initlistcity(province_id, city_id, area_id)
      // this.initshop()
    },
    submit() {
      if (!this.name) {
        uni.showToast({
          title: "请输入姓名",
          icon: "none",
        });
        return;
      }
      if (!this.phone) {
        uni.showToast({
          title: "请输入手机号",
          icon: "none",
        });
        return;
      }
      // 判断手机号是否正确
      if (!/^1[3456789]\d{9}$/.test(this.phone)) {
        uni.showToast({
          title: "手机号格式不正确",
          icon: "none",
        });
        return;
      }

      if (!this.province) {
        uni.showToast({
          title: "请选择地址",
          icon: "none",
        });
        return;
      }
      if (!this.address) {
        uni.showToast({
          title: "请输入具体地址",
          icon: "none",
        });
        return;
      }
      if (this.id) {
        let obj = JSON.parse(JSON.stringify(this.$api.user.addressPUT));
        obj.url = obj.url + "/" + this.id;
        this.$http(this.$api.user.addressPUT, {
          id: this.id,
          name: this.name,
          phone: this.phone,
          province: this.province,
          city: this.city,
          district: this.district,
          address: this.address,
          isDefault: this.value ? 1 : 0,
        }).then((res1) => {
          if (res1.code == 200) {
            uni.showToast({
              title: "修改成功",
              icon: "none",
            });
            setTimeout(() => {
              uni.navigateBack({
                delta: 1,
              });
            }, 1000);
          }
        });
      } else {
        this.$http(this.$api.user.address, {
          name: this.name,
          phone: this.phone,
          province: this.province,
          city: this.city,
          district: this.district,
          address: this.address,
          isDefault: this.value ? 1 : 0,
        }).then((res1) => {
          if (res1.code == 200) {
            uni.showToast({
              title: "添加成功",
              icon: "none",
            });
            setTimeout(() => {
              uni.navigateBack({
                delta: 1,
              });
            }, 1000);
          }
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
    margin: 24rpx;
    padding: 24rpx;
    background: #fff;
    box-sizing: border-box;

    view {
      align-items: center;
      display: flex;
      padding: 30rpx 12rpx;
      border-bottom: 2rpx solid #ededed;

      text {
        display: inline-block;
        width: 150rpx;
        font-size: 30rpx;
        font-family: PingFangSC, PingFangSC-Medium;
        font-weight: 700;
        text-align: left;
        color: #333333;
      }
    }

    view:nth-child(3) {
      padding: 012rpx;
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
