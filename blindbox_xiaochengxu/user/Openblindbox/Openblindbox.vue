<template>
	<view class="boxmh" :style="`background-image:url(${imgUrl + 'bjbox.png'})`">
		<!-- <view class="boxmh" :style="`background-image:url(../../static/images/bjbox.png)`"> -->
		<image style="width: 750rpx;height: 100vh;position: fixed;z-index: 100;" v-if="notactive"
			@click="notactive=false;mp3audo()" :src="imgUrl + '未中奖.png'" mode="" />
		<image style="width: 750rpx;height: 100vh;position: fixed;z-index: 100;" v-if="boxactive"
			@click="boxactive=false;show=true;mp3stop()" :src="imgUrl + '已中奖.png'" mode="" />
		<!-- 	<image style="width: 750rpx;height: 100vh;position: fixed;z-index: 100;" v-if="boxactive" @click="boxactive=false;show=true" src="../../static/images/中奖弹窗.gif" mode="" /> -->
		<navbar back :title="'开盲盒'" @onBack="goBack" :background="'transparent'"></navbar>
		<view class="box" style="padding-top: 350rpx;">
			<image class="box_bj" v-if="!sudushow" :src="imgUrl + 'bj1.png'" mode="" />
			<image class="box_bj" v-else :src="imgUrl + 'watch.gif'" mode="" />
			<!-- 未中奖弹窗.gif -->
			<!--    <view class="box_list">
        <view
          v-for="(item, index) in 9"
          :key="index"
          class="grid-item"
          :class="{ highlighted: index === highlightedIndex }"
          @click="handleClick(index)"
        >
          <image :src="$imgRoute + cjImg" mode="" />
        </view>
      </view> -->
		</view>
		<view class="btn" @click="submit_box">
			<!-- {{ mhNumber !== 0 ? `免费开盒次数${mhNumber}次` : mhPrice + `元开盒` }} -->
			<image style="width: 100%;height: 100%;" :src="imgUrl + 'kq.gif'" mode="" />
		</view>
		<!-- <view v-else class="btn" :style="`background-image:url(${imgUrl + '37.png'})`" @click="submit_box">
			一元开盒
		</view> -->

		<!--   <view style="margin: 0 54rpx">
      <u-notice-bar
        icon=""
        :text="text1"
        direction="column"
        color="#333"
        bgColor="transparent"
      ></u-notice-bar>
    </view> -->
		<view class="" style="text-align: center;color: #fff;" @click="textmh=true">
			<!-- 盲盒规则 -->
			<image style="width: 300rpx;height: 100rpx;" :src="imgUrl + '开盲盒规则.gif'" mode="" />
		</view>
		<u-modal :show="textmh" :title="title" :mask-close-able="true" z-index="1011" :content='content'
			confirm-text="关闭" @confirm="textmh=false">
			<scroll-view scroll-y class="gzlist">
				<view class="title">
					<view></view>开盲盒规则 <view></view>
				</view>
				<u-parse :content="content"></u-parse>
			</scroll-view>

		</u-modal>

	</view>
	<u-popup :show="show" mode="center" bgColor="transparent" @close="show = false;mp3audo()" @open="show = true">
		<view class="boxPopup flex flex-col items-center justify-center">
			<view class="closebox" @click="show = false;mp3audo()">
				<u-icon name="close" color="#666" size="18"></u-icon>
			</view>
			<view class="boxPopup-title" v-if="datashop || textbox">{{ textbox ? textbox : "恭喜你抽中了" + datashop.name
        }}<text v-if="lotteryshow && datashop">，并幸运的获得一份免费礼物</text>
				<text v-if="lotteryshow && !datashop">，幸运的是您获得了一份免费礼物</text>
			</view>
			<image v-if="datashop" class="boxPopup-box" :src="$imgRoute + cjImg" mode=""></image>
			<view class="boxPopup-btn" @click="tplink();mp3stop()" v-if="!textbox || lotteryshow">立即领取</view>
			<view class="boxPopup-btn" @click="show = false;mp3audo()" v-else>关闭</view>
		</view>
	</u-popup>
	<u-popup :show="show1" mode="bottom" @close="show1 = false" @open="open" round="30">
		<view class="zfbox">
			<view class="title">支付</view>
			<view class="selectbox">请选择省市:
				<view class="selectbox_sq1"><qc-region :arr="cityarr" @region="resgclick" :color="'#2F3334'" /></view>
			</view>
			<view class="selectbox">请选择商圈:<picker @change="bindPickerChange" :value="index" :range="array1"
					range-key="name">
					<view class="selectbox_sq">{{ array1[index1].name || "暂无商圈" }}</view>
				</picker>
			</view>
			<view class="selectbox">请选择分类:<picker @change="bindPickerChange1" :value="index" :range="array"
					range-key="name">
					<view class="selectbox_sq">{{ array[index].name }}</view>
				</picker>
			</view>
			<view class="price">支付金额:<text>¥{{ mhPrice }}.00</text></view>
			<view class="btn" @click="submit_price">去支付</view>
		</view>
	</u-popup>
	<phone :phone="showphone" @phone1="phoneshow" />
</template>

<script>
	const innerAudioContext = wx.createInnerAudioContext({
		useWebAudioImplement: false, // 是否使用 WebAudio 作为底层音频驱动，默认关闭。对于短音频、播放频繁的音频建议开启此选项，开启后将获得更优的性能表现。由于开启此选项后也会带来一定的内存增长，因此对于长音频建议关闭此选项
	});
	// import tabbar from '/user/components/tabbar/tabbar.vue'
	export default {
		components: {
			// tabbar,
		},
		data() {
			return {
				imgUrl: this.$imgUrl,
				content: ``,
				array: [
					[]
				],
				array1: [
					[]
				],
				index: 0,
				index1: 0,
				show: false,
				show1: false,
				showphone: false,
				text1: [],
				mhNumber: 0,
				tabList: [],
				datashop: null,
				cityarr: "",
				arrcity: [0, 0, 0],
				orderNo: "",
				textbox: "",
				spinning: false,
				highlightedIndex: 0,
				sudu: 200,
				sudushow: false,
				time: null,
				time1: null,
				cjImg: uni.getStorageSync("userInfo").lotteryImg.img,
				mhPrice: uni.getStorageSync("userInfo").mhPrice,
				lotteryshow: false,
				// 未中奖
				notactive: false,
				// 中奖
				boxactive: false,
				// 盲盒规则
				textmh: false,
			};
		},
		onLoad(options) {
			let obj = JSON.parse(JSON.stringify(this.$api.business.protocol));
			obj.url = obj.url + "/4";
			this.$http(obj, {}).then((res) => {
				this.content = res.data.content;
			});
		
			this.inittype();
		},
		onShow() {
			this.mhNumber = uni.getStorageSync("userInfo").mhNumber;
			this.initlist1();
			innerAudioContext.src = this.imgUrl + '背景音乐.wav';
			innerAudioContext.play(); // 播放
			innerAudioContext.onEnded(() => {
				innerAudioContext.play();
			});
			// this.initlistcity()
		},
		// 页面销毁
		onUnload() {
			innerAudioContext.stop();
		},
		methods: {
			mp3audo() {
				innerAudioContext.src = this.imgUrl + '背景音乐.wav'
				innerAudioContext.play(); // 播放
				innerAudioContext.onEnded(() => {
					innerAudioContext.play();
				});
			},
			mp3stop(){
				innerAudioContext.stop()
			},
			lotteryGift() {
				// lotteryGift
				this.$http(this.$api.user.lotteryGift).then((res) => {
					console.log();
					this.lotteryshow = res.data;
				});
			},
			async startLottery() {
				// innerAudioContext.stop();
				innerAudioContext.src = this.imgUrl + '中奖转盘.mp3'
				if (this.spinning) return;
				this.spinning = true;
				// innerAudioContext.src =
				//   this.$imgRoute + uni.getStorageSync("userInfo").lotteryImg.mp3;
				innerAudioContext.play(); // 播放
				while (this.spinning) {
					for (let i = this.lastStoppedIndex; i < 9; i++) {
						await this.highlightItem(i);
					}

					// 从头开始
					this.lastStoppedIndex = 0;
				}
			},
			highlightItem(index) {
				console.log("开始抽奖");
				return new Promise((resolve) => {
					this.time = setTimeout(() => {
						this.highlightedIndex = index;

						const duration = index === 9 - 1 ? 0 : 500;

						if (this.sudushow) {
							this.sudu += 40;
						}
						// >= Math.floor(Math.random() * (9 - 3 + 1) + 0) * 40 + 200
						if (this.sudu ) {
							this.highlightedIndex = -1;
							console.log("该停了");
							this.sudushow=true
							setTimeout(()=>{
								innerAudioContext.stop();
								this.sudushow=false
								this.boxbinde(1);
								this.lotteryGift();
							},3000)
							return
							// clearTimeout(this.time);
							// clearTimeout(this.time1);
							// this.time = null;
							// this.time1 = null;
						// 	if (!this.time && !this.time1) {
						
						// 	}
							this.spinning = false;
							this.sudushow = false;
							this.sudu = 200;
							return;
						}
						if (this.sudu == 100) {
							this.sudushow = true;
						}
						if (!this.sudushow && this.sudu != 100) {
							this.sudu -= 10;
							console.log(this.sudu);
						}
						this.time1 = setTimeout(() => {
							this.highlightedIndex = -1;
							resolve();
						}, this.sudu);
					}, 100);
				});
			},
			initlistcity(provinceId, cityId, areaId) {
				this.$http(this.$api.yonghu.shopList, {
					provinceId: provinceId,
					cityId: cityId,
					areaId: areaId,
				}).then((res) => {
					this.array1 = res.data;
					this.array1.unshift({
						name: "不限商圈",
						cityId: "",
					});
				});
				// console.log();
			},
			resgclick(ele) {
				this.arrcity = [];
				let province_id = ele[0].code + "0000000000";
				let city_id = ele[1].code + "00000000";
				let area_id = ele[2].code + "000000";
				this.arrcity = [province_id, city_id, area_id];
				this.cityarr =
					ele[1].name == "市辖区" ?
					ele[0].name + " " + ele[2].name :
					ele[0].name + "" + ele[1].name + "" + ele[2].name;
				this.initlistcity(province_id, city_id, area_id);
			},
			initlist1() {
				this.$http(this.$api.yonghu.sendList, {}).then((res) => {
					this.text1 = res.data.map((item) => {
						return "你的好友" + item.userName + "赠送了你一个盲盒";
					});
					this.mhNumber += Number(this.text1.length);
				});
			},
			inittype() {
				this.$http(this.$api.yonghu.typeList, {}).then((res) => {
					this.array = res.data;
					this.array.unshift({
						name: "全部",
						id: "",
					});
				});
			},
			phoneshow(e) {
				this.showphone = e;
			},
			changeTab(item) {
				this.currentTab = item.id;
			},
			goBack() {
				uni.navigateBack({
					delta: 1,
				});
			},
			gobanner(e) {
				this.$nav(`/user/richText/richText?title=banner`);
			},
			submit_box() {
				if (this.time1) {
					return this.$toast("正在抽奖，请勿重复点击！！");
				}
				if (!this.$phoennumber()) {
					this.showphone = true;
				} else {
					if (this.mhNumber == 0) {
						this.show1 = true;
					} else {
						this.startLottery();
					}
				}

				// console.log(this.$phoennumber(), '123123123');
			},
			tuikuan() {
				// this.orderNo
				this.$http(this.$api.business.mhRefund, {
					orderNo: this.orderNo,
				}).then((res) => {
					if (res.code != 200) {
						this.$toast(res.msg);
						return;
					}
					this.$toast(res.data);
				});
			},
			boxbinde(type) {
				let that = this;
				let obj = {};
				if (type) {} else {
					obj = {
						areaId: this.arrcity[2] ?
							this.arrcity[2] :
							uni.getStorageSync("area_id") + "000000",
						type: 1,
					};

					if (this.array[this.index].id) {
						obj["typeId"] = this.array[this.index].id;
					}
					if (this.array1[this.index1].id) {
						obj["releId"] = this.array1[this.index1].id;
					}
				}
				this.textbox = "";
				this.$http(this.$api.yonghu.lottery, obj).then((res) => {
					if (res.code == 200) {
						if (type) {
							this.mhNumber--;
						}
						that.$http(that.$api.user.userDetail, {}).then((res1) => {
							that.userinfor = res1.data;
							uni.setStorageSync("userInfo", res1.data);
						});
						that.initlist1();
						this.datashop = res.data;
						// this.show = true;
						this.boxactive = true
						innerAudioContext.src = this.imgUrl + '已中奖.mp3'
						innerAudioContext.play(); // 播放
						innerAudioContext.onEnded(() => {
							innerAudioContext.stop();
						});
						
					} else {
						if (!type) {
							that.tuikuan();

							// that.$toast(res.msg)
						}
						// this.show = true;
						// innerAudioContext.src = this.imgUrl + '礼花.mp3'
						// innerAudioContext.play(); // 播放
						innerAudioContext.src = this.imgUrl + '未中奖.mp3'
						innerAudioContext.play(); // 播放
						innerAudioContext.onEnded(() => {
							innerAudioContext.stop();
						});
						this.notactive = true
						this.textbox = res.msg;
						console.log(res.msg, "res.msgres.msgres.msgres.msg");
					}
					
					console.log(res);
				});
			},
			bindPickerChange(e) {
				console.log(e);
				this.index1 = e.detail.value;
			},
			bindPickerChange1(e) {
				this.index = e.detail.value;
			},
			submit_price() {
				let that = this;
				uni.showLoading({
					title: "拉起付款中...",
					mask: true,
				});
				this.orderNo = "";
				this.$http(this.$api.yonghu.payMh, {}).then((res) => {
					that.orderNo = res.data.orderNo;
					uni.hideLoading();
					let {
						appId,
						nonceStr,
						packageVal,
						paySign,
						signType,
						timeStamp,
					} = res.data.wxOrder;
					wx.requestPayment({
						timeStamp: timeStamp,
						nonceStr: nonceStr,
						package: packageVal,
						signType: signType,
						paySign: paySign,
						success(respones) {
							that.$toast("支付成功");
							that.show1 = false;
							// that.boxbinde()
							that.startLottery();
						},
						fail(res) {
							that.$toast("放弃支付");
						},
					});
					// uni.requestPayment({
					// 	"provider": "wxpay",
					// 	"orderInfo": {
					// 		"appid": appId,  // 微信开放平台 - 应用 - AppId，注意和微信小程序、公众号 AppId 可能不一致
					// 		"noncestr": nonceStr, // 随机字符串
					// 		"package": 'Sign=WXPay',        // 固定值
					// 		"prepayid": packageVal, // 统一下单订单号
					// 		"timestamp": timeStamp,        // 时间戳（单位：秒）
					// 		"sign": paySign// 签名，这里用的 MD5/RSA 签名
					// 	},
					// 	success(res) { },
					// 	fail(e) { }
					// })
				});
			},
			// 跳转详情
			tplink() {
				if (!this.lotteryshow) {
					innerAudioContext.stop();
					this.show = false;
					this.$nav(`/user/boxdetail/boxdetail?id=${this.datashop.userKqId}`);
				} else {
					this.$nav(`/user/Receivegift`);
				}
			},
		},
	};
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

	.h180 {
		height: 190rpx;
	}

	.boxmh {
		background-color: #eb592b;
		background-size: 100% 100%;
		min-height: 100vh;

		.box {
			display: flex;
			width: 618rpx;
			height: 620rpx;
			margin: 0 auto;
			position: relative;

			.box_list {
				width: 560rpx;
				height: 560rpx;
				position: absolute;
				top: 50rpx;
				left: 58rpx;
				display: flex;
				flex-wrap: wrap;
				box-sizing: border-box;

				view {
					width: 135rpx;
					height: 135rpx;
					border-radius: 24rpx;
					margin-right: 24rpx;
					margin-bottom: 24rpx;
					position: relative;
					border: 8rpx solid transparent;

					image {
						width: 100rpx;
						height: 100rpx;
						position: absolute;
						top: 50%;
						left: 50%;
						transform: translate(-50%, -50%);
					}
				}
			}

			.box_bj {
				width: 618rpx;
				height: 620rpx;
			}

			.grid-item {
				opacity: 0.4;
			}

			.grid-item.highlighted {
				border: 8rpx solid #fff;
				opacity: 1;
				/* 高亮颜色 */
			}

			@keyframes highlightAnimation {
				0% {
					border: 8rpx solid transparent;
				}

				25% {
					border: 8rpx solid #fff;
				}

				50% {
					border: 8rpx solid transparent;
				}

				75% {
					border: 8rpx solid #fff;
				}

				100% {
					border: 8rpx solid transparent;
				}
			}

			.grid-item:nth-child(2n + 1) {
				background: #fdf1b8;
			}

			.grid-item:nth-child(2n) {
				background: #fedf88;
			}
		}

		.btn {
			width: 618rpx;
			height: 110rpx;
			border-radius: 48rpx;
			background-size: 100% 100%;
			color: #fff;
			text-align: center;
			line-height: 90rpx;
			margin: 26rpx auto 28rpx;
		}

		.gzlist {
			width: 100%;
			height: 434rpx;
			background: #ffffff;
			border-radius: 12rpx;
			box-sizing: border-box;

			.title {
				width: 100%;
				display: flex;
				justify-content: center;
				align-items: center;
				padding: 0 0 24rpx;

				view:nth-child(1) {
					display: block;
					width: 114rpx;
					height: 6rpx;
					background: linear-gradient(270deg, #eb592b, rgba(240, 144, 114, 0));
					margin-right: 24rpx;
				}

				view:nth-child(2) {
					display: block;
					width: 114rpx;
					height: 6rpx;
					background: linear-gradient(90deg, #eb592b, rgba(240, 144, 114, 0));
					margin-left: 24rpx;
				}

				height: 56rpx;
				font-size: 40rpx;
				font-family: PingFang SC,
				PingFang SC-Semibold;
				font-weight: 600;
				text-align: left;
				color: #ed581d;
			}
		}
	}

	.zfbox {
		min-height: 514rpx;
		background: linear-gradient(180deg, #ffcfbf 0%, #ffffff 35%);
		border-radius: 60rpx 60rpx 0rpx 0rpx;
		padding: 24rpx;

		.title {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #333333;
			margin-bottom: 40rpx;
			text-align: center;
		}

		.selectbox {
			display: flex;
			align-items: center;
			margin: 0 0 24rpx 0;

			.selectbox_sq {
				width: 402rpx;
				background: #ffffff;
				border: 2rpx solid rgba(0, 0, 0, 0.1);
				border-radius: 12rpx;
				padding: 20rpx 24rpx;
				margin-left: 24rpx;

				box-sizing: border-box;
			}

			.selectbox_sq1 {
				width: 402rpx;
				padding-left: 24rpx;
				border: 2rpx solid rgba(0, 0, 0, 0.1);
				background: #ffffff;
				margin-left: 24rpx;
				border-radius: 12rpx;
				box-sizing: border-box;
			}
		}

		.price {
			text {
				font-size: 24rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				text-align: left;
				color: #ed581d;
				margin-left: 24rpx;
			}

			margin-bottom: 44rpx;
		}

		.btn {
			width: 702rpx;
			height: 90rpx;
			background: linear-gradient(270deg, #eb592b, #f09072);
			border-radius: 46rpx;
			text-align: center;
			line-height: 90rpx;
			color: #fff;
		}
	}

	.boxPopup {
		width: 578rpx;
		max-height: 514rpx;
		background: linear-gradient(180deg, #ffcfbf 0%, #ffffff 25%);
		border-radius: 16rpx;
		padding: 24rpx;
		box-sizing: border-box;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
		position: relative;

		.closebox {
			position: absolute;
			right: 24rpx;
			top: 24rpx;
		}

		.boxPopup-title {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			text-align: center;
			color: #333333;
			max-width: 500rpx;
			white-space: pre-wrap;
		}

		.boxPopup-box {
			width: 306rpx;
			height: 262rpx;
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
			margin: 24rpx 0 0 0;
		}

		.boxPopup-close {
			width: 64rpx;
			height: 64rpx;
		}
	}
</style>