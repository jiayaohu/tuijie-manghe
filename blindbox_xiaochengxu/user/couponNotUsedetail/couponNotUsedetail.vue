<template>
	<videosee :video="video" :back="back"></videosee>

	<view class="swiper">
		<u-swiper :list="swiperlist" keyName="image" @change="e => current = e.current" height="562rpx"
			imgMode="scaleToFill" radius="0">
		</u-swiper>
		<view class="navbar flex items-center">
			<view class="navbar_left flex items-center" @click="_back()">
				<image :src="imgUrl + '5.png'" mode=""></image>
			</view>
			<!-- <view class="navbar_center">卡券详情</view> -->
		</view>
	</view>
	<view class="box1">
		<view class="box1-top flex items-center justify-between">
			<view class="box1-top-left">
				<text>{{ shopdetail.name || '' }}</text>
				<!-- <text>¥{{ shopdetail.price || 0 }}</text> -->
			</view>
			<view class="box1-top-right">
				{{ shopdetail.expiredTime.split(' ')[0] }}前使用
			</view>
		</view>
		<view class="line"></view>
		<view class="box1-bottom flex items-center justify-between"
			@click="$nav(`/user/store/store?title=${shopdetail.businessName}&busId=${shopdetail.busId}`)">
			<view class="">
				<view class="tit">{{ shopdetail.businessName }}</view>
				<view class="price"> {{ shopdetail.businessAddress }}</view>
			</view>
			<view class="flex items-center">
				<view class="price2"><text>￥</text><text>{{ shopdetail.price || 0 }}</text></view>
				<view class="btn" @click.stop.prevent="banckcard">退卡券</view>
			</view>

		</view>
	</view>
	<view class="box3">
		<view class="share" @click="show = true">转赠</view>
		<view class="mg24 flex items-center ">
			<image class="line" :src="imgUrl + '18.png'" mode=""></image>
			<view class="line-text">使用说明</view>
		</view>
		<view class="box3-text">请到门店后出示二维码给店员扫码核销</view>
		<view class="box3-code flex justify-center">
			<image :src="code" mode="" @click="lookImg(code)"></image>
		</view>
		<view>
			<image v-for="item, index in detailImgList" :src="item" mode="" />
		</view>
		<text style="font-size: 26rpx;color:#666;">{{ shopdetail.content }}</text>
	</view>
	<view class="status-text">{{ shopdetail.businessName }} 在售卡券（{{ total }}）</view>
	<view v-for="(item, index) in list" :key="index" @click="$nav(`/user/couponDetail/couponDetail?id=${item.id}`)">
		<view class="flex items-center list-item">
			<view style="position: relative;margin-right: 24rpx;" class="video"
				@click.stop.prevent="video = item.explainVideo ? $imgRoute + item.explainVideo : ''">
				<image :src="$imgRoute + (item.urlList ? item.urlList[0] : '')" mode=""></image>
				<view class="videobox" v-if="item.explainVideo">
					<image :src="imgUrl + 'bf.png'" mode="scaleToFill" /> 视频讲解
				</view>
			</view>
			<view class="">
				<view class="list-item-tit">{{ item.name }}</view>
				<view class="list-item-price">
					<text>￥</text>
					<text>{{ item.price }}</text>
					<text>￥{{ item.lineationPrice }}</text>
				</view>
				<view class="list-item-address">{{ item.businessAddress }}</view>
				<view class="btnright">
					<image :src="imgUrl + 'dw.png'" mode="scaleToFill" />
					{{ item.distance || 0 }}km
				</view>
			</view>
		</view>
		<u-popup :show="show" mode="center" closeable :round="10" @close="show = false" @open="open" closeOnClickOverlay>
			<view style="width: 578rpx;height: 626rpx;background: linear-gradient(180deg,#ffcfbf 0%, #ffffff 25%);
padding:24rpx;border-radius: 16rpx;">
				<view style="text-align: center;margin-bottom: 30rpx;">转送规则</view>
				<view style="height: 436rpx;overflow-y:auto;">
					<u-parse :content="content"></u-parse>
				</view>
				<view
					style="width: 308rpx;height: 82rpx;text-align: center;line-height: 82rpx;background: linear-gradient(270deg,#eb592b, #f09072);border-radius: 42rpx;color:#fff;margin:56rpx auto 0; "
					@click="submitshare1()">
					确定</view>
			</view>
		</u-popup>
		<u-popup :show="show1" closeable mode="center" :round="10" @close="show1 = false" @open="open" closeOnClickOverlay>
			<view style="width: 578rpx;height: 656rpx;background: linear-gradient(180deg,#ffcfbf 0%, #ffffff 25%);
padding:24rpx;box-sizing: border-box;border-radius: 16rpx;">
				<view style="margin-bottom: 30rpx;">选择礼盒</view>
				<scroll-view scroll-x style="width:530rpx;">
					<view style="white-space: nowrap;">
						<image @click="changemp3(item, index)" :class="{ 'active': index == activeindex }"
							style="width: 164rpx;height: 164rpx;margin-right: 24rpx;" v-for="item, index in boxlist"
							:src="$imgRoute + item.img" mode="scaleToFill" />
					</view>
				</scroll-view>
				<view style="margin-bottom: 30rpx;">赠言</view>

				<u--textarea v-model="value1" placeholder="请输入"></u--textarea>
				<!-- <view
					style=""
					@click="submitshare()">
					装入礼盒</view> -->
				<button open-type="share" style="width: 308rpx;
						height: 82rpx;
						text-align: center;
						line-height: 82rpx;
						background: linear-gradient(270deg, #eb592b, #f09072);
						border-radius: 42rpx;
						color: #fff;
						margin: 56rpx auto 0;
						font-size: 30rpx;
						font-family: PingFang SC, PingFang SC-Semibold;
						font-weight: 600;
						text-align: center;" class="btn">装入礼盒</button>
			</view>
		</u-popup>
	</view>
</template>

<script>
const innerAudioContext = wx.createInnerAudioContext({
	useWebAudioImplement: false // 是否使用 WebAudio 作为底层音频驱动，默认关闭。对于短音频、播放频繁的音频建议开启此选项，开启后将获得更优的性能表现。由于开启此选项后也会带来一定的内存增长，因此对于长音频建议关闭此选项
})
export default {
	data() {
		return {
			imgUrl: this.$imgUrl,
			shopdetail: null,
			swiperlist: [],
			detailImgList: [],
			list: [],
			total: 0,
			pageNum: 1,
			pageSize: 10,
			code: '',
			video: '',
			show: false,
			show1: false,
			content: '',
			activeindex: 0,
			boxlist: [],
			value1: '',
			audio: '',

		};
	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initshoplist()
	},
	onShareAppMessage: function (ops) {
		//转发事件来源。
		//button：页面内转发按钮；
		//menu：右上角转发菜单
		innerAudioContext.stop() // 停止
		innerAudioContext.destroy() // 释放音频资源
		this.show1=false

		return {
			title: `${uni.getStorageSync('userInfo').userName}赠送的一个礼盒`, //转发的标题。当前小程序名称
			path: `/user/index/index?id=${this.shopdetail.id}&userId=${uni.getStorageSync('userInfo').id}&username=${uni.getStorageSync('userInfo').userName}&type=1&value1=${this.value1}&cardid=${this.boxlist[this.activeindex].id}&cardIfoid=${this.id}&kj=1`, //转发的路径
			imageUrl: this.$imgRoute + this.boxlist[this.activeindex].img,//自定义图片路径 支持PNG及JPG。显示图片长宽比是 
		}
	},
	onLoad(options) {
		this.id = options.id
		this.shopinit()
	},
	onShow() {
		this.$http(this.$api.user.boxlist).then(res => {
			this.boxlist = res.data
		})

		let objbox = JSON.parse(JSON.stringify(this.$api.business.protocol))
		objbox.url = objbox.url + `/7`
		this.$http(objbox).then(res => {
			this.content = res.data.content
		})
	},

	methods: {
		changemp3(item, index) {
			innerAudioContext.stop() // 停止
			innerAudioContext.destroy() // 释放音频资源
			this.activeindex = index

			innerAudioContext.src = this.$imgRoute + item.audio

			innerAudioContext.play() // 播放



		},
		submitshare1() {
			this.show = false
			this.show1 = true
			this.changemp3(this.boxlist[0], 0)

		},
		submitshare() {


		},
		back() {
			this.video = ''
		},
		lookImg(code) {
			uni.previewImage({
				urls: [code], //‘ 图片列表
				current: 0, // 当前显示图片的索引
				indicator: 'default' // 图片指示器样式，默认为圆点
			})
		},
		tplink(item) {
			uni.navigateBack({
				delta: 1,
				success: function () {
					uni.redirectTo({
						url: `/user/couponDetail/couponDetail?id=${item.id}`,
					})
				}
			})
		},
		banckcard() {
			let that = this
			uni.showModal({
				title: '提示',
				content: '是否要退卡券',
				success: function (res) {
					if (res.confirm) {
						that.$http(that.$api.yonghu.commodityrefund, {
							id: that.id
						}).then(res => {
							if (res.code != 200) {
								that.$toast(res.msg)
								return
							} else {
								that.$toast('退卡成功，金额会在24小时内返回到您的账户')
								// uni.navigateBack()
							}

							// setTimeout(() => {
							// 	that.$nav('', 3)

							// }, 2000);

						})
					} else if (res.cancel) {
						console.log('您已取消');
					}
				}
			});

		},
		_back() {
			uni.navigateBack()
		},
		initshoplist() {
			this.$http(this.$api.yonghu.type_list, {
				busId: this.shopdetail.busId,
				pageNum: this.pageNum,
				pageSize: this.pageSize
			}).then(res => {
				this.total = res.data.total
				if (res.data.rows.length > 0) {
					this.list = [...this.list, ...res.data.rows]
				} else {
					this.pageNum--
				}

			})

		},
		getcode() {
			uni.request({
				url: this.$rootUrl + '/api/commodity/getCode/' + this.id,
				header: {
					"Authorization": 'Bearer ' + uni.getStorageSync('token')
				},
				responseType: 'arraybuffer',
				success: (res) => {
					this.code = "data:image/png;base64," + uni.arrayBufferToBase64(res.data)
				}
			});

		},
		shopinit() {
			let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.commodity1))
			objbox.url = objbox.url + `/${this.id}`
			this.$http(objbox, {}).then(res => {
				this.shopdetail = res.data
				this.getcode()
				this.swiperlist = res.data.coverImgList.map(item => {
					return {
						image: this.$imgRoute + item
					}
				})
				this.detailImgList = res.data.detailImgList.map(item => {
					return this.$imgRoute + item
				})
				console.log(this.swiperlist);
				this.initshoplist()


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
.swiper {
	// margin: 0 24rpx 30rpx;
	// width: 100%;
	height: 562rpx;
	position: relative;


	::v-deep .u-swiper {
		height: 562rpx !important;
	}

	.navbar {
		color: #fff;
		position: fixed;
		top: 100rpx;

		.navbar_center {
			font-size: 34rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #ffffff;
			margin-left: 236rpx;
		}

		.navbar_left {
			font-size: 28rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #2f3334;
			margin-left: 24rpx;

			image {
				width: 40rpx;
				height: 40rpx;
			}

			view {
				margin-right: 6rpx;
			}
		}
	}

}

.box1 {
	// height: 170rpx;
	background: #ffffff;
	border-radius: 12rpx;
	margin: 18rpx 24rpx 24rpx;
	padding: 0 24rpx;
	box-sizing: border-box;

	.box1-top {
		padding: 24rpx 0;
		box-sizing: border-box;

		.box1-top-left {
			text:nth-child(1) {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #333333;
			}

			text:nth-child(2) {
				font-size: 26rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				text-decoration: line-through;
				color: #999999;
			}
		}

		.box1-top-right {
			font-size: 26rpx;
			font-family: PingFang SC, PingFang SC-Regular;
			font-weight: 400;
			color: #999999;
		}
	}

	.line {
		height: 2rpx;
		background: #f5f6f7;
	}

	.box1-bottom {
		padding: 24rpx 0;
		box-sizing: border-box;

		.price2 {
			margin-right: 24rpx;

			text:nth-child(1) {
				font-size: 20rpx;
				font-family: DIN Alternate, DIN Alternate-Bold;
				font-weight: 700;
				color: #cc3138;
			}

			text:nth-child(2) {
				font-size: 40rpx;
				font-family: DIN Alternate, DIN Alternate-Bold;
				font-weight: 700;
				color: #cc3138;
			}
		}
	}

	.tit {
		max-width: 390rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		overflow: hidden;
		text-overflow: ellipsis;
		margin-bottom: 12rpx;
	}

	.price {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;

	}

	.btn {
		width: 196rpx;
		height: 78rpx;
		border: 2rpx solid #ed581d;
		border-radius: 12rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		text-align: center;
		color: #ed581d;
		line-height: 78rpx;
	}
}

.box3 {
	background: #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 24rpx;
	box-sizing: border-box;
	position: relative;

	.share {
		width: 196rpx;
		height: 78rpx;
		background: linear-gradient(270deg, #eb592b, #f09072);
		border-radius: 12rpx;
		text-align: center;
		line-height: 78rpx;
		color: #fff;
		position: absolute;
		right: 12rpx;
		top: 24rpx;
	}

	.box3-text {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
		margin-bottom: 24rpx;
		margin-left: 14rpx;
	}

	.box3-code {
		image {
			width: 234rpx;
			height: 234rpx;
			margin-bottom: 60rpx;
		}
	}

	.mg24 {
		margin-bottom: 12rpx;
	}

	.line {
		width: 6rpx;
		height: 36rpx;
	}

	.line-text {
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Medium;
		font-weight: 500;
		color: #333333;
		margin-left: 8rpx;
	}
}

.status-text {
	font-size: 30rpx;
	font-family: PingFang SC, PingFang SC-Medium;
	font-weight: 500;
	color: #333333;
	margin: 0 24rpx 24rpx;

}

.list-item {
	height: 268rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 0 24rpx;
	box-sizing: border-box;
	// margin-top: 24rpx;
	margin: 24rpx;
	position: relative;

	image {
		width: 220rpx;
		height: 220rpx;
		margin-right: 24rpx;
	}

	.list-item-tit {
		width: 200rpx;
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #333333;
		margin-bottom: 24rpx;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}

	.list-item-price {
		margin-bottom: 24rpx;

		text:nth-child(1) {
			font-size: 20rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #cc3138;
		}

		text:nth-child(2) {
			font-size: 40rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			color: #cc3138;
			margin-right: 12rpx;
		}

		text:nth-child(3) {
			font-size: 26rpx;
			font-family: DIN Alternate, DIN Alternate-Bold;
			font-weight: 700;
			text-decoration: line-through;
			color: #999999;
		}
	}

	.videobox {
		position: absolute;
		width: 220rpx;
		height: 48rpx;
		bottom: 6rpx;
		background: rgba(0, 0, 0, 0.70);
		border-radius: 0rpx 0rpx 12rpx 12rpx;
		color: #FFF;
		display: flex;
		justify-content: center;
		align-items: center;
		font-size: 22rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #ffffff;

		image {
			width: 32rpx;
			height: 32rpx;
			border-radius: 12rpx;

		}
	}

	.btnright {
		display: flex;
		align-items: center;
		position: absolute;
		right: 24rpx;
		bottom: 24rpx;

		image {
			width: 48rpx;
			height: 48rpx;
			margin-right: 14rpx;

		}

		font-size: 28rpx;
		font-family: PingFang SC,
		PingFang SC-Regular;
		font-weight: 400;
		text-align: left;
		color: #666666;
	}

	.list-item-address {
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 2;
		width: 268rpx;
		font-size: 28rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #666666;
		overflow: hidden;
		text-overflow: ellipsis;
	}

}


.active {
	border: 2rpx solid #EB592B;
	border-radius: 12rpx;
}
</style>