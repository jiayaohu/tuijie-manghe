<template>
	<navbar :title="'邀请记录'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view v-for="(item, index) in list" :key="index">
			<view class="item flex items-center justify-between"
				:class="{ 'item2 flex items-center justify-between': list.length - 1 == index }">
				<view class="item-left flex items-center">
					<image :src="$imgRoute+item.userAvatar" mode=""></image>
					<text>{{item.userName}}</text>
				</view>
			</view>
			<view class="line" v-if="list.length - 1 !== index"></view>
		</view>
		<view v-if="!list.length" style="text-align: center;margin-top: 100rpx;">暂无数据</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			list: [],
			pageNum:1,
			pageSize:10,
		};
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initlist()
	},
	onLoad(options) {
		this.initlist()

	},
	methods: {
		initlist(){
			this.$http(this.$api.yonghu.inviterlist, {pageNum:this.pageNum,pageSize:this.pageSize}).then(res => {
				if(res.data.rows.length>0){
					this.list=[...this.list,...res.data.rows]
				}else{
					this.pageNum--
					this.$toast('没有更多用户了')
				}
			
			})

		},
		goBack() {
			uni.navigateBack()
		},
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
	padding: 24rpx 24rpx;
	box-sizing: border-box;
	background: #ffffff;
	border-radius: 12rpx;
	min-height: 100vh;

	.line {
		height: 2rpx;
		background: #f4f4f4;
		margin: 22rpx 0 26rpx 111rpx;
	}

	image {
		width: 82rpx;
		height: 82rpx;
		border-radius: 50%;
		margin-right: 24rpx;
	}

	.item {

		.item-left {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #333333;

		}

	}

	.item2 {
		margin-bottom: 0;

		.item-left {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;

			text:nth-child(1) {

				margin-right: 40rpx;
			}
		}

		.selImg {
			image {
				width: 64rpx;
				height: 36rpx;
			}
		}
	}
}
</style>