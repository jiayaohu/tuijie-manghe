<template>
	<navbar :title="'账号'" back @onBack="goBack"></navbar>
	<view class="contain">
		<view v-for="(item, index) in list" :key="index" @click="$nav('/salesman/accountNumber/accountNumbers?id='+item.id)">
			<view class="item flex items-center justify-between"
				:class="{ 'item2 flex items-center justify-between': list.length - 1 == index }">
				<view class="item-left flex items-center">
					<text>{{ item.userName }}</text>
					<text>{{ item.phone }}</text>
				</view>
				<view class="selImg flex" >
					<view style="margin-right: 24rpx;">总收益：{{item.brokerSumPrice}}</view>
					<image @click.stop.prevent="changeStatus(item)" :src="imgUrl + '42.png'" mode="" v-if="item.busStatus == 0"></image>
					<image @click.stop.prevent="changeStatus(item)" :src="imgUrl + '43.png'" mode="" v-else></image>
				</view>
			</view>
		</view>
	</view>
	<view class="footer">
		<view class="footer_contain" @click="jump()">
			<view class="footer_contain_btn">新开账号</view>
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
		getList() {
			this.$http(this.$api.business.newAccountList, {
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
		changeStatus(item) {
			let busStatus = item.busStatus == 0 ? 1 : 0

			this.$http(this.$api.business.editUser, {
				id: item.id,
				busStatus
			}).then(res => {
				if (res.code !== 200) {
					this.$toast(res.msg)
					return
				}
				this.pageNum = 1
				this.list = []
				this.getList()
			})
		},
		jump() {
			this.$nav(`/salesman/newAccount/newAccount`)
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
	padding: 40rpx 24rpx;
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