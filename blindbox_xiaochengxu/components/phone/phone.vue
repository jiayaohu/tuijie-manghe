<template>
    <view class="common-dialog" v-if="phone" @click.stop.prevent="submit">
        <u-popup :show="'true'" @close="close" @open="open" round="10" closeOnClickOverlay>
            <view class="phonebox">
                <button
                    style="background: linear-gradient(270deg,#eb592b, #f09072);border-radius: 12rpx;color:#fff;magin:24rpx;"
                    open-type="getPhoneNumber" @getphonenumber="getphonenumber">绑定手机号</button>
            </view>
        </u-popup>
    </view>
</template>

<script>
export default {
    name: "phone",
    props: {
        visible: Boolean, // 控制弹窗的显示/隐藏
        phone: Boolean, // 传入的手机号
    },
    methods: {
        submit() {
            this.$emit('phone1', false)
        },
        getphonenumber(e) {
            let that = this
            console.log(e.detail.code)
            // user
			
            this.$http(this.$api.yonghu.user, { code: e.detail.code,recId:uni.getStorageSync('recId') }).then(res => {
                that.$http(that.$api.user.userDetail, {}).then(res1 => {
                    uni.setStorageSync('userInfo', res1.data)
                })
                uni.navigateTo({ url: '/pages/login/login' })
                that.$emit('phone1', false)
                that.$toast('绑定成功')
            })


        },
    },
}
</script>

<style lang="scss">
.common-dialog {
    position: fixed;
    top: 0;
    left: 0;
    width: 100vw;
    height: 100vh;
    background: rgba(0, 0, 0, 0.5);
    display: flex;
    align-items: center;
    justify-content: center;
    z-index: 100;
}

.dialog-content {
    background: #fff;
    padding: 20px;
    border-radius: 8px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}
</style>