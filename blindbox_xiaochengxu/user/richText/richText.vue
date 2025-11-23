<template>
	<navbar back :title="title" @onBack="goBack"></navbar>
	<view class="contain">
		<view class="contain1">
			<u-parse :content="content"></u-parse>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				title: '',
				id: '',
				content: ''
			};
		},
		onLoad(options) {
			this.title = options.title
			this.id = options.id
			this.content = uni.getStorageSync('banner').content

		},
		onUnload() {
			console.log('xiaohui');
			uni.removeStorageSync('banner')
		},
		onShow() {
			if (this.id) {
				this.getCon()
			}
		},
		methods: {
			goBack() {
				uni.navigateBack(-1)
			},
			getCon() {
				let objbox = JSON.parse(JSON.stringify(this.$api.business.protocol))
				objbox.url = objbox.url + `/${this.id}`
				this.$http(objbox).then(res => {
					this.content = res.data.content
				})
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
		margin: 24rpx;

		.contain1 {
			background: #ffffff;
			border-radius: 12rpx;
			padding: 24rpx;
			box-sizing: border-box;
		}

	}
</style>