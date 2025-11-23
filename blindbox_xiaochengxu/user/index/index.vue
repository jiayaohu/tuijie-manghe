<template>
	<videosee :video="video" :back="back"></videosee>
	<view class="navbar flex items-center">
		<view class="navbar_left flex items-center" @click="dingwei()">
			<image :src="imgUrl + '7.png'" mode=""></image>
			<view class="">{{ area_name }}</view>

			<!-- <image :src="imgUrl + '9.png'" mode=""></image> -->
		</view>
		<view class="navbar_center">推介盲盒</view>
	</view>
	<view :style="`background: url(${imgUrl}6.png);background-size: 100% 100%;
		background-repeat: no-repeat;`" class='headerbg'>
		<!-- <image class='headerbg' :src="imgUrl+'6.png'" mode="aspectFill"></image> -->
		<view class="swiper">
			<u-swiper :list="swiperlist" keyName="image" @change="e => current = e.current" height="400rpx"
				imgMode="scaleToFill" indicator indicatorMode="dot" circular @click="gobanner">
			</u-swiper>
		</view>
	</view>
	<view class="flex items-center justify-between notic">
		<u-notice-bar :text="texbox" :direction="'column'" bgColor="#fff" color="#ED581D"></u-notice-bar>
		<!-- <image class='notic-img1' :src="imgUrl + '10.png'"></image>
			<view class="">jeishao!!!!!!!!!!</view> -->
		<!-- <image class='notic-img2' :src="imgUrl + '8.png'"></image> -->
	</view>
	<view class="flex items-center justify-between margin24">
		<view :style="`background: url(${imgUrl}11.png);background-size: 100% 100%;
			background-repeat: no-repeat;`" class="box" @click="$nav(`/user/Openblindbox/Openblindbox`)">
			<view class="text1">精选盲盒</view>
			<view class="text2">惊喜连连</view>
		</view>
		<view :style="`background: url(${imgUrl}12.png);background-size: 100% 100%;
			background-repeat: no-repeat;`" class="box" @click="$nav(`/user/allCoupons/allCoupons`)">
			<view class="text1">优选卡券</view>
			<view class="text2">查看详情</view>
		</view>
	</view>
	<view class="tabStyle">
		<scroll-view scroll-x="true" class="scrollStyle" @scroll="scroll">
			<block v-for="(item, index) in tabList" :key="index">
				<view class="tabStyle_item" @click="changeTab(item)">
					<view class="tabStyle_item2 flex flex-col items-center"
						:class="{ 'tabStyle_item2_active': item.id == currentTab }">
						<view>{{ item.name }}</view>
						<image v-if="item.id == currentTab" :src="imgUrl + '13.png'" mode=""></image>
					</view>

				</view>
			</block>
		</scroll-view>
	</view>
	<view class="margin24">
		<view v-for="(item, index) in list" :key="index" @click="$nav(`/user/couponDetail/couponDetail?id=${item.id}`)">
			<view class="flex items-center list-item" v-if="item.price">
				<view style="position: relative;margin-right: 24rpx;" class="video" @click.stop.prevent="seevideo(item)">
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
			<view class="" v-else style="margin-top: 24rpx;text-align: center;">
				人家是有底线的
			</view>
		</view>
		<view v-if="!list.length" style="text-align: center;margin-top: 100rpx;">暂无数据</view>
	</view>
	<view class="h180"></view>
	<u-popup :show="show" mode="center" bgColor="transparent" @close="show = false" @open="show = true">
		<view class="boxPopup flex flex-col items-center justify-center" v-if="user_lw">
			<view class="boxPopup-title">{{ user_lw.userId ? '你的好友' + user_lw.username + '赠送了你一个盲盒' : user_lw.name }}
			</view>
			<image class="boxPopup-box" :src="imgUrl + '14.png'" mode=""></image>
			<view class="boxPopup-btn" @click="mhsubmit()">立即开启</view>
			<image class="boxPopup-close" :src="imgUrl + '15.png'" mode="" @click="show = false"></image>
		</view>
		<phone :phone="showphone" @phone1="phoneshow" style="z-index: 999999999;" />
	</u-popup>
	
	<u-popup :show="show1" closeable mode="center" :round="10" @close=" closemp31"
		@open="open">
		<view style="width: 578rpx;height: 656rpx;background: linear-gradient(180deg,#ffcfbf 0%, #ffffff 25%);
padding:24rpx;box-sizing: border-box;border-radius: 16rpx;text-align: center;">
			<view style="margin-bottom: 30rpx;">{{ sharname }}赠送了你一个礼盒</view>
			<view style="width: 124rpx;text-align: center;color:#fff;font-size: 22rpx;line-height: 48rpx; position: absolute;
    right: 0;
height: 48rpx;
background: rgba(0,0,0,0.60);
border-radius: 12rpx 0rpx 0rpx 12rpx;" @click="closemp3">{{ mp3show ? '打开声音' : '关闭声音' }}</view>
			<image style="width: 338rpx;height: 338rpx;margin-top: 24rpx;" :src="$imgRoute + cardimg" mode="scaleToFill" />
			<scroll-view scroll-x style="width:530rpx;">
				<view style="white-space: nowrap;">
					<image @click="changemp3(item, index)" :class="{ 'active': index == activeindex }"
						style="width: 164rpx;height: 164rpx;margin-right: 24rpx;" v-for="item, index in boxlist"
						:src="$imgRoute + item.img" mode="scaleToFill" />
				</view>
			</scroll-view>
			<view>{{ value1 }}</view>
			<button style="width: 308rpx;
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
						text-align: center;" class="btn" @click="shouxai">收下</button>
		</view>
	</u-popup>
	<tabbar :current="0" />
</template>

<script>
const innerAudioContext = wx.createInnerAudioContext({
	useWebAudioImplement: false // 是否使用 WebAudio 作为底层音频驱动，默认关闭。对于短音频、播放频繁的音频建议开启此选项，开启后将获得更优的性能表现。由于开启此选项后也会带来一定的内存增长，因此对于长音频建议关闭此选项
})
// import tabbar from '/user/components/tabbar/tabbar.vue'
export default {
	components: {
		// tabbar,
	},
	data() {
		return {
			show1: false,
			showphone: false,
			imgUrl: this.$imgUrl,
			swiperlist: [
				[]
			],
			cityarr: '北京市',
			swiperlist1: [],
			texbox: [],
			phonenumber: '123',
			tabList: [],
			currentTab: 1,
			list: [],
			show: false,
			user_lw: null,
			pageNum: 1,
			pageSize: 10,
			mhNumber: 0,
			area_name: '',
			latitude: null,
			longitude: null,
			video: '',
			audio: '',
			cardimg: '',
			mp3show: true,
			sharname: '小猪',
			value1: '',


		};
	},
	onShareAppMessage(res) {
		if (res.from === 'button') { // 来自页面内分享按钮
			console.log(res.target)
		}
		return {
			title: '推介盲盒',
			path: `/user/index/index?scene=${uni.getStorageSync('userInfo').id}`
		}
	},
	onLoad(options) {
		wx.showShareMenu({
		  withShareTicket: true,
		  menus: ['shareAppMessage', 'shareTimeline']
		})
		let that = this
		console.log('00000000000000000000000000000000000000000000000', options);
		if (options.scene) {
			uni.setStorageSync('scene', options.scene)
		}
		this.init()
		if (options.value1&&options.kj) {
			this.show1 = true
			this.sharname = options.username
			this.value1 = options.value1
			let url = JSON.parse(JSON.stringify(this.$api.user.box))
			url.url += '/' + options.cardid
			this.$http(url).then(res => {
				this.mp3show = true
				this.user_lw = options
				this.cardimg = res.data.img
				this.audio = res.data.audio
				innerAudioContext.src = this.$imgRoute + this.audio

				innerAudioContext.play() // 播放

			})
			return

		} else {
			// 		console.log(res);
			if (options.userId&&!options.value1) {
				uni.setStorageSync('recId', options.userId)
				this.user_lw = options
				this.show = true
			} else {
				this.$http(this.$api.user.userDetail, {}).then(res1 => {
					that.mhNumber = res1.data.mhNumber
					if (res1.data.mhNumber > 0) {
						that.user_lw = {
							name: '每日精选盲盒'
						}
						that.show = true

					}

				})
			}
		}



	},
	onReachBottom() {
		console.log('触底');
		this.pageNum++
		this.initshop()
	},
	onShow() {
		let that = this
		this.$http(this.$api.user.userDetail, {}).then(res1 => {
			this.userinfor = res1.data
			uni.setStorageSync('userInfo', res1.data)
		})
		wx.getSetting({
			success(res) {
				console.log(res, 'userLocation');
				if (!res.authSetting['scope.userLocation']) {
					wx.authorize({
						scope: 'scope.userLocation',
						success() {
							// 用户已经同意保存到相册功能，后续调用 wx.saveImageToPhotosAlbum 接口不会弹窗询问
							that.location()
						}
					})
				} else {
					that.location()
				}
			}
		})

	},
	methods: {
		shouxai() {
			this.$http(this.$api.yonghu.harvest, {
				userId: this.user_lw.userId,
				releId: this.user_lw.id,
				randomStr: this.user_lw.cardIfoid
			}).then(res => {
				if (res.code == 200) {
					this.$toast('领取成功')
					this.show1 = false

				} else {
					this.$toast(res.msg)
				}

			})
		},
		closemp3() {

			if (this.mp3show) {
				innerAudioContext.stop();
			} else {
				innerAudioContext.play() // 播放
			}
			this.mp3show = !this.mp3show

		},
		closemp31() {
			this.show1 = false;
			innerAudioContext.stop();
		},
		seevideo(item) {
			if (item.explainVideo) {
				this.video = this.$imgRoute + item.explainVideo

			} else {
				this.$nav(`/user/couponDetail/couponDetail?id=${item.id}`)
			}
		},
		back() {
			this.video = ''
		},
		phoneshow(e) {
			this.showphone = e
		},
		location() {
			let that = this
			wx.getLocation({
				type: 'wgs84', // 返回可以用于wx.openLocation的经纬度
				success: (res) => {
					this.longitude = res.longitude
					this.latitude = res.latitude
					uni.setStorageSync('latitude', res.latitude)
					uni.setStorageSync('longitude', res.longitude)

					that.$http(that.$api.yonghu.citygetCode, {
						lng: res.longitude,
						lat: res.latitude
					}).then(res1 => {
						console.log(JSON.parse(res1.data));
						that.area_name = JSON.parse(res1.data)
							.result.addressComponent
							.district

						uni.setStorageSync('area_id', JSON.parse(res1.data).result
							.addressComponent
							.adcode)
						uni.setStorageSync('area_name', JSON.parse(res1.data)
							.result.addressComponent
							.district)
						that.initshop()
					})
				},
				fail: (err) => {
					console.error('获取位置失败', err);
				}
			});
		},
		resgclick(ele) {
			let province_id = ele[0].code + '0000000000'
			let city_id = ele[1].code + '00000000'
			let area_id = ele[2].code + '000000'
			console.log(province_id, city_id, area_id);
			this.cityarr = ele[1].name == '市辖区' ? ele[0].name : ele[1].name
		},
		mhsubmit() {
			if (!this.$phoennumber()) {
				this.showphone = true
				return
			}
			if (this.user_lw.userId) {
				this.$http(this.$api.yonghu.harvest, {
					userId: this.user_lw.userId,
					releId: this.user_lw.id,
					randomStr: this.user_lw.cardIfoid
				}).then(res => {
					if (res.code == 200) {
						this.$toast('领取成功')
						this.show = false
						setTimeout(() => {
							this.$nav('/user/Openblindbox/Openblindbox')
						}, 1000);
					} else {
						this.$toast(res.msg)
					}

				})
			} else {
				this.show = false
				setTimeout(() => {
					this.$nav('/user/Openblindbox/Openblindbox')
				}, 1000);
			}

		},
		init() {
			this.$http(this.$api.yonghu.bannerList, {}).then(res => {
				this.swiperlist1 = res.data
				this.swiperlist = res.data.map(item => {
					return {
						image: this.$imgRoute + item.imgUrl
					}
				})
				console.log(this.swiperlist);
			})
			this.$http(this.$api.yonghu.bussList, {}).then(res => {
				this.texbox = res.data.map(item => {
					console.log((item));
					return '欢迎' + item + '入驻'
				})
			})
			this.inittype()


		},
		inittype() {
			this.$http(this.$api.yonghu.typeList, {}).then(res => {
				this.tabList = res.data
				this.tabList.unshift({
					name: '全部',
					id: ''
				})
				this.currentTab = res.data[0].id
			})
		},
		initshop() {
			this.$http(this.$api.yonghu.type_list, {
				typeId: this.currentTab,
				pageNum: this.pageNum,
				pageSize: this.pageSize,
				latitude: this.latitude,
				longitude: this.longitude,
				// areaId: uni.getStorageSync('area_id') + '000000'
			}).then(res => {
				if (res.data.rows.length > 0) {
					if (this.pageNum == 1) {
						return this.list = res.data.rows
					}
					this.list = [...this.list, ...res.data.rows]
				} else {
					if (this.pageNum != 1) this.pageNum--
					if (this.list[this.list.length - 1].price) {
						this.list = [...this.list, '人家是有底线的']
					}

					// this.$toast('没有更多商品了')
				}

			})

		},
		dingwei() {
			console.log('/123123');

		},
		changeTab(item) {
			this.list = []
			this.currentTab = item.id
			this.pageNum = 1
			this.initshop()
		},
		gobanner(e) {
			uni.setStorageSync('banner', this.swiperlist1[e])
			this.$nav(`/user/richText/richText?title=banner`)
		},


	}
}
</script>

<style>
page {
	background: #f2fbfe;
}
</style>
<style lang="scss" scoped>
.margin24 {
	margin: 0 24rpx;
}

.myVideo {}

.h180 {
	height: 190rpx;
}

.headerbg {
	max-height: 800rpx;
	width: 100%;
	// position: fixed;
	// background-size: 100% 100%;
	// z-index: -1;
	padding: 200rpx 0 0;
	box-sizing: border-box;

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
		color: #000000;
		width: 750rpx;
		text-align: center;
		// margin-left: 160rpx;
	}
}

.navbar_left {
	font-size: 28rpx;
	font-family: PingFang SC, PingFang SC-Regular;
	font-weight: 400;
	color: #2f3334;
	margin-left: 24rpx;
	position: fixed;
	top: 105rpx;
	left: 24rpx;

	image {
		width: 40rpx;
		height: 40rpx;
	}

	view {
		margin-right: 6rpx;
	}
}

.swiper {
	margin: 0 24rpx 30rpx;
	// width: 100%;
	height: 400rpx;

	::v-deep .u-swiper-indicator__wrapper__dot {
		width: 16rpx !important;
		height: 16rpx !important;
		border-radius: 50%;
	}

	::v-deep .u-swiper {
		height: 400rpx !important;
	}

	.indicator {
		@include flex(row);
		justify-content: center;

		&__dot {
			height: 6rpx;
			width: 20rpx;
			border-radius: 4rpx;
			opacity: 0.3;
			background: #ffffff;
			margin: 0 5px;
			transition: background-color 0.3s;


		}
	}
}

.notic {
	height: 82rpx;
	background: rgba(255, 255, 255, 0.40);
	border: 1rpx solid #ffffff;
	border-radius: 12rpx;
	margin: 24rpx;
	padding: 0 24rpx;
	box-sizing: border-box;

	.notic-img1 {
		width: 34rpx;
		height: 34rpx;
		margin-right: 10rpx;
	}

	.notic-img2 {
		width: 34rpx;
		height: 34rpx;
	}
}

.box {
	width: 340rpx;
	height: 196rpx;
	padding: 40rpx;
	box-sizing: border-box;

	.text1 {
		font-size: 36rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		margin-bottom: 12rpx;
	}

	.text2 {
		font-size: 26rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #5a4445;
	}
}

.tabStyle {
	// height: 348rpx;
	margin-left: 24rpx;
	margin-top: 40rpx;

	.scrollStyle {
		white-space: nowrap;
		width: 100%;
		// margin-top: 30rpx;
	}

	.tabStyle_item {
		// width: 320rpx;
		display: inline-block; // 图片的外层定义成行内元素才可进行滚动
		margin: 0 52rpx 0 0;

	}

	.tabStyle_item2 {
		font-size: 32rpx;
		font-family: PingFang SC, PingFang SC-Regular;
		font-weight: 400;
		color: #333333;
	}

	.tabStyle_item2_active {
		font-size: 32rpx;
		font-family: PingFang SC, PingFang SC-Semibold;
		font-weight: 600;
		color: #ed581d;
		// margin-bottom: 6rpx;

		image {
			width: 40rpx;
			height: 40rpx;
		}
	}
}

.list-item {
	height: 268rpx;
	background: #ffffff;
	border-radius: 12rpx;
	padding: 0 24rpx;
	box-sizing: border-box;
	margin-top: 24rpx;
	position: relative;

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
		}
	}

	image {
		width: 220rpx;
		height: 220rpx;
		border-radius: 12rpx;

	}

	.list-item-tit {
		// width: 200rpx;
		width: 410rpx;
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
}

.boxPopup {
	.boxPopup-title {
		width: 442rpx;
		font-size: 40rpx;
		font-family: PingFang SC, PingFang SC-Medium;
		font-weight: 500;
		text-align: center;
		color: #ffffff;
		margin-bottom: 24rpx;
	}

	.boxPopup-box {
		width: 330rpx;
		height: 282rpx;
		margin-bottom: 24rpx;
	}

	.boxPopup-btn {
		width: 308rpx;
		height: 82rpx;
		background: linear-gradient(270deg, #eb592b, #f09072);
		border-radius: 42rpx;
		font-size: 30rpx;
		font-family: PingFang SC, PingFang SC-Medium;
		font-weight: 500;
		text-align: center;
		color: #ffffff;
		line-height: 82rpx;
		margin-bottom: 40rpx;
	}

	.boxPopup-close {
		width: 64rpx;
		height: 64rpx;
	}
}
</style>