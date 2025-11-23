<template>
    <view class="content" v-if="video">
        <view>
            <view style="position: fixed;z-index: 200;top:200rpx;left:24rpx;color:#fff" @click="submit()">关闭视频</view>
            <video style="width: 100%;height:100vh;	position: fixed;left: 0;top: 0;z-index: 100;" id="myVideo" :src="video"
                @error="videoErrorCallback" :danmu-list="danmuList" enable-danmu danmu-btn controls requestFullScreen />
        </view>
    </view>
</template>
<script>
export default {
    props: {
        video: {
            type: String,
            default: ''
        },
        back: {
            type: Function,
            default: () => {}
        }
    },
    data() {
        return {
            IMG_URL: this.IMG_URL + 'index/',
            showvideo: false,
        }
    },
    onLoad() {
        // 初始化只执行一次

    },
    methods: {
        // 函数
        submit() {
           this.back()
        },

    }
}
</script>
<style scoped lang="scss"></style>