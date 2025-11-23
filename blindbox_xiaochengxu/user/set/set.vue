<template>
	<navbar :title="'设置'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view v-for="(item,index) in list" :key="index" @click="jump(item)">
			<view class="flex items-center justify-between">
				<view class="flex items-center">
					<image :src="imgUrl+item.img" mode="" class="img1"></image>
					{{item.title}}
				</view>
				<image :src="imgUrl+'17.png'" mode="" class="img2"></image>
			</view>
			<view class="line" v-if="list.length-1!==index"></view>
			<!-- <view class="line" v-else></view> -->
		</view>
		<view class="" v-if="type==1||type==2" @click="hzxy()">
			<view class="line"></view>
			<view class="flex items-center justify-between">
				<view class="flex items-center">
					<image :src="type==1?`${imgUrl}sjicon.png`:`${imgUrl}dlicon.png`" mode="" class="img1"></image>
					{{type==1?'商家':'代理'}}合作协议
				</view>
				<image :src="imgUrl+'17.png'" mode="" class="img2"></image>
			</view>
		</view>

	</view>

</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				list: [{
					id: 1,
					img: '44.png',
					title: '用户协议'
				}, {
					id: 2,
					img: '45.png',
					title: '隐私政策'
				}, {
					id: 3,
					img: '46.png',
					title: '关于我们'
				}],
				type: uni.getStorageSync('type')
			};
		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			jump(item) {
				this.$nav(`/user/richText/richText?id=${item.id}&title=${item.title}`)
			},
			hzxy() {
				let id
				if (this.type == 1) {
					id = 5 //商家
				} else if (this.type == 2) {
					// 代理
					id = 6
				}
				this.$nav(`/user/richText/richText?id=${id}&title=合作协议`)
			}
		}
	}
</script>

<style>
	page {
		background: #f6f7f8;
	}
</style>
<style lang="scss" scoped>
	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		padding: 30rpx 24rpx;
		box-sizing: border-box;
		margin: 24rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #333333;

		.line {
			height: 2rpx;
			background: #f4f4f4;
			margin: 28rpx 0 32rpx;
		}

		.img1 {
			margin-right: 12rpx;
		}

		image {
			width: 42rpx;
			height: 42rpx;
		}
	}
</style>