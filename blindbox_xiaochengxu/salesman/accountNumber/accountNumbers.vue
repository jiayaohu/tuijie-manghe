<template>
	<navbar :title="'开通商家'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view v-for="(item, index) in list" :key="index">
			<view class="item ">
				<image style="width: 654rpx;
height: 328rpx;
background: rgba(0,0,0,0.00);
border-radius: 12rpx;margin-bottom: 24rpx;" :src="$imgRoute + item.img" mode="scaleToFill" />
				<view class="item-left ">
					<view style="
font-size: 36rpx;
font-family: PingFang SC, PingFang SC-Semibold;
margin-bottom: 24rpx;
font-weight: 600;
text-align: left;
color: #333333;">{{item.nickName}}</view>
					<text>{{item.address}}</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			list: [],
			pageNum: 1,
			pageSize: 10
		};
	},
	onShow() {
		this.getList()
	},
	onLoad(options) {
		console.log(options);
		this.getList(options.id)
	},
	onReachBottom() {
		this.lower()
	},
	methods: {
		goBack() {
			uni.navigateBack()
		},
		lower() {
			this.pageNum++
			this.getList()
		},
		getList(id) {
			this.$http(this.$api.business.businessList, {
				recId: id,
				pageNum: this.pageNum,
				pageSize: this.pageSize
			}).then(res => {
				if (res.data.rows) {
					if (this.pageNum != 1) {
						this.list = [...this.list, ...res.data.rows]
					} else {
						this.list = [...res.data.rows]
					}

				} else {
					if (this.pageNum != 1) {
						this.pageNum--
					}
				}
			})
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
	padding: 40rpx 24rpx 12rpx;
	box-sizing: border-box;
	background: #ffffff;
	border-radius: 12rpx;

	.item {
		margin-bottom: 40rpx;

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

.footer {
	position: fixed;
	bottom: 80rpx;

	.footer_contain {
		width: 750rpx;


		.footer_contain_btn {
			// width: 702rpx;
			margin: 0 24rpx;
			height: 90rpx;
			background: linear-gradient(270deg, #eb592b, #f09072);
			border-radius: 46rpx;
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Semibold;
			font-weight: 600;
			text-align: center;
			color: #ffffff;
			line-height: 90rpx;
		}
	}
}
</style>