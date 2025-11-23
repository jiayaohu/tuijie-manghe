<template>
	<navbar back :title="'完善信息'" @onBack="goBack"></navbar>
	<view class="contain1">
		<view class="flex items-center justify-between">
			<view class="sex" v-for="(item, index) in sex" :key="index" @click="current = index">
				<view class="flex flex-col items-center">
					<image class="img" :class="{ 'selImg': current == index }"
						:src="current == index ? `${imgUrl + item.selimg}` : `${imgUrl + item.img}`" mode=""></image>
					<view class="text">{{ item.text }}</view>
				</view>
			</view>
		</view>
		<view class="btn" @click="subnmit()">确定</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			sex: [ {
				text: '男',
				img: '4.png',
				selimg: '3.png'
			},{
				text: '女',
				img: '1.png',
				selimg: '2.png'
			}],
			current: 0
		};
	},
	methods: {
		goBack(){
			uni.navigateBack()
		},
		subnmit() {
			this.$http(this.$api.yonghu.user, { sex: this.current }).then(res1 => {
				this.$toast('修改成功')
				setTimeout(() => {
					uni.navigateBack()
				}, 1000);

			})
		},
	}
}
</script>

<style>
page {
	background: #F6F7F8;
}
</style>
<style lang="scss" scoped>
.contain1 {
	height: 100vh;
	background: #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 248rpx 0 0;
	box-sizing: border-box;
}

.sex {
	padding: 0 78rpx;
	box-sizing: border-box;
}

.img {
	width: 186rpx;
	height: 186rpx;
	margin-bottom: 78rpx;
}

.selImg {
	width: 234rpx;
	height: 234rpx;
	margin-bottom: 24rpx;
}

.text {
	font-size: 30rpx;
	font-family: PingFang SC, PingFang SC-Regular;
	font-weight: 400;
	color: #333333;
}

.btn {
	// width: 654rpx;
	height: 90rpx;
	background: linear-gradient(270deg, #eb592b, #f09072);
	border-radius: 46rpx;
	line-height: 90rpx;
	text-align: center;
	font-size: 30rpx;
	font-family: PingFang SC, PingFang SC-Semibold;
	font-weight: 600;
	color: #ffffff;
	margin: 290rpx 24rpx 0;
}
</style>