<template>
	<navbar :title="'盲盒详情'" back @onBack="goBack"></navbar>
	<view class="flex items-center failText" v-if="!isSuccess">
		审核失败原因：{{auditContent}}
	</view>
	<view class="contain">
		<view class="input1 flex items-center justify-between">
			<view class="flex items-center">
				<view class="input1-tip">分类</view>
				<view class="" v-if="isSuccess">
					{{activefl}}
				</view>
				<view class="" v-else>
					<picker @change="bindPickerChangefl" :range="array" range-key="name">
						<view class="uni-input">{{ activefl || '请选择分类' }}</view>
					</picker>
				</view>
			</view>
			<image :src="imgUrl + '17.png'" mode=""></image>
		</view>
		<view class="line"></view>
		<view class="tiptext">封面图</view>
		<view class="ImgContain">
			<view class="loopImg" v-for="(item, index) in imgList" :key="index">
				<image :src="$imgRoute + item" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="del(index, 1)" v-if="!isSuccess"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg(1)" v-if="!isSuccess"></image>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">盲盒名称</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.name"
						:disabled="isSuccess" disabledColor="#fff">
					</up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">发行量</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.hairNum"
						@change="change" type="number" :disabled="true" disabledColor="#fff"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">日发行量</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.hairNumDay"
						@change="change" type="number" :disabled="true" disabledColor="#fff"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center">
			<view class="flex items-center">
				<view class="input1-tip2">划线价格</view>
				<view class="input1-con"> <up-input placeholder="请输入内容" border="none" v-model="info.lineationPrice"
						@change="change" type="number" :disabled="true" disabledColor="#fff"></up-input></view>
			</view>
		</view>
		<view class="line"></view>
		<view class="input1 flex items-center justify-between">
			<view class="flex items-center">
				<view class="input1-tip">截止日期</view>
				<view class="" v-if="isSuccess">{{info.expiredTime}}</view>
				<view class="" v-else>
					<picker mode="date" :value="info.expiredTime" @change="bindDateChange">
						<view class="uni-input">{{ info.expiredTime }}</view>
					</picker>
				</view>

			</view>
			<image :src="imgUrl + '17.png'" mode=""></image>
		</view>
		<view class="line"></view>
		<view class="tiptext">详情图片</view>
		<view class="ImgContain">
			<view class="loopImg" v-for="(item, index) in imgList2" :key="index">
				<image :src="$imgRoute + item" mode="" class="imgcon"></image>
				<image :src="imgUrl + '40.png'" mode="" class="close" @click="del(index, 2)" v-if="!isSuccess"></image>
			</view>
			<image :src="imgUrl + '41.png'" mode="" class="add" @click="addImg(2)" v-if="!isSuccess"></image>
		</view>
		<view class="line"></view>
		<view class="tiptext">性别</view>
		<view class="ImgContain" v-if="isSuccess">
			<view class="sexbox">
				<image :src="imgUrl + (info.sex==0 ? 'active.png' : 'active_none.png')" mode="" /> 不限
			</view>
			<view class="sexbox">
				<image :src="imgUrl + (info.sex == '1' ? 'active.png' : 'active_none.png')" mode="" />男
			</view>
			<view class="sexbox">
				<image :src="imgUrl + (info.sex == 2 ? 'active.png' : 'active_none.png')" mode="" />女
			</view>

		</view>
		<view class="ImgContain" v-else>
			<view class="sexbox" @click="info.sex = 0">
				<image :src="imgUrl + (info.sex==0 ? 'active.png' : 'active_none.png')" mode="" /> 不限
			</view>
			<view class="sexbox" @click="info.sex = 1">
				<image :src="imgUrl + (info.sex == '1' ? 'active.png' : 'active_none.png')" mode="" />男
			</view>
			<view class="sexbox" @click="info.sex = 2">
				<image :src="imgUrl + (info.sex == 2 ? 'active.png' : 'active_none.png')" mode="" />女
			</view>

		</view>
		<view class="line"></view>
		<view class="tiptext">详细文字</view>
		<view class="ImgContain">
			<u--textarea v-model="info.content" placeholder="请输入详细文字" :disabled="isSuccess"></u--textarea>

		</view>
		<view class="line"></view>
		<view class="tiptext">预付金额：￥{{ info.hairNum ? Number(info.hairNum * 4) : 0 }}</view>
		<!-- 	<view class="line" v-if="!isSuccess"></view>
		<view class="tiptext" v-if="!isSuccess">支付方式</view>
		<view class="ImgContain1" v-if="!isSuccess">
			<view class="sexbox" @click="activeprice = 0">
				<image :src="imgUrl + (activeprice != 0 ? 'active_none.png' : 'active.png')" mode="" />
				余额(可用余额：￥{{ balance || 0 }})
			</view>
			<view class="sexbox" @click="activeprice = 1">
				<image :src="imgUrl + (activeprice != 1 ? 'active_none.png' : 'active.png')" mode="" />微信
			</view>
		</view> -->
	</view>

	<view class="btn" @click="submit()" v-if="!isSuccess">重新提交</view>
	<view style="height: 30rpx;"></view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				id: '',
				dwbox: '',
				activefl: '',
				array: [],
				activesex: '',
				activeprice: '0',
				date: '',
				info: {
					type: "",
					typeId: "",
					coverImg: "",
					name: "",
					hairNum: "",
					hairNumDay: "",
					lineationPrice: "",
					expiredTime: "",
					detailImg: "",
					sex: "",
					content: "",
					prepayPrice: "",
					payType: "",
					price: '', //卡券上新价格
				},
				imgList: [], //封面图
				imgList2: [], //详情图片
				balance: 0, //可提现金额
				isSuccess: false,
				auditContent: ''
			};
		},
		onLoad(options) {
			this.id = options.id
			this.getDetail()
			this.date = this.dateFormat(new Date().getTime())
		},
		onShow() {


		},
		methods: {
			goBack() {
				uni.navigateBack()
			},
			getDetail() {
				let that = this
				let objbox = JSON.parse(JSON.stringify(this.$api.yonghu.commodity))
				objbox.url = objbox.url + `/${this.id}`
				this.$http(objbox, {}).then(res => {
					let data = res.data
					if (data.auditStatus == 0 || data.auditStatus == 1) {
						this.isSuccess = true
					} else {
						this.isSuccess = false
					}
					this.info = res.data
					this.info = {
						...this.info,
						type: data.type,
						typeId: data.typeId,

						name: data.name,
						hairNum: data.hairNum,
						hairNumDay: data.hairNumDay,
						lineationPrice: data.lineationPrice,
						expiredTime: data.expiredTime,
						sex: data.sex,
						content: data.content,
						prepayPrice: data.prepayPrice,
						payType: data.payType,
						price: data.price, //卡券上新价格
					}
					this.auditContent = data.auditContent
					this.imgList = data.coverImgList
					this.imgList2 = data.detailImgList
					that.$http(that.$api.business.typeList).then(respoens => {
						that.array = respoens.data
						respoens.data.find(item => {
							if (item.id == data.typeId) {
								that.activefl = item.name

							}
						})
					})
					that.$http(that.$api.business.getUserPurse).then(respoens2 => {
						that.balance = respoens2.data.balance
					})
				})
			},
			dateFormat(time) {
				let date = new Date(time);
				let year = date.getFullYear();
				// 在日期格式中，月份是从0开始的，因此要加0，使用三元表达式在小于10的前面加0，以达到格式统一  如 09:11:05
				let month = date.getMonth() + 1 < 10 ? "0" + (date.getMonth() + 1) : date.getMonth() + 1;
				let day = date.getDate() < 10 ? "0" + date.getDate() : date.getDate();
				let hours = date.getHours() < 10 ? "0" + date.getHours() : date.getHours();
				let minutes = date.getMinutes() < 10 ? "0" + date.getMinutes() : date.getMinutes();
				let seconds = date.getSeconds() < 10 ? "0" + date.getSeconds() : date.getSeconds();
				// 拼接
				// return year + "年" + month + "月" + day + "日" + hours + ":" + minutes + ":" + seconds;

				return year + "-" + month + "-" + day;

				// return hours + ":" + minutes;
			},
			bindDateChange(e) {
				this.info = {
					...this.info,
					expiredTime: e.detail.value
				}
				// this.date = e.detail.value
				// console.log('e.detail.value', e.detail);
				// console.log('e.detail.value', e.detail.value);
			},
			bindPickerChangefl(e) {
				let classifyName = ""

				let current = this.array[e.detail.value]
				this.activefl = current.name
				console.log('e.detail.value', e.detail.value, current);
				this.info = {
					...this.info,
					typeId: current.id
				}

			},
			dw() {
				wx.getLocation({
					type: 'wgs84', // 返回可以用于wx.openLocation的经纬度
					success: (res) => {
						const latitude = res.latitude;
						const longitude = res.longitude;
						this.dwbox = latitude + ',' + longitude
						this.$toast('获取成功')
					},
					fail: (err) => {
						console.error('获取位置失败', err);
					}
				});
			},
			getclassifyList() {
				this.$http(this.$api.business.typeList).then(res => {
					this.array = res.data
				})
				this.$http(this.$api.business.getUserPurse).then(res => {
					this.balance = res.data.balance

				})
			},
			addImg(type) {
				let that = this
				// 从相册选择上传的照片
				uni.chooseImage({
					count: 6, //默认9
					sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
					sourceType: ['album'], //从相册选择
					success: function(res) {
						uni.showLoading({
							mask: true,
							title: '上传中'
						})
						console.log('chooseImageRes', res.tempFilePaths);
						const tempFilePaths = res.tempFilePaths
						for (var i = 0; i < tempFilePaths.length; i++) {
							uni.uploadFile({
								url: that.$rootUrl + '/api/common/upload', //接口地址
								filePath: tempFilePaths[i],
								name: 'file',
								header: {
									'X-Requested-With': 'XMLHttpRequest',
									"Accept": "application/json",
									"Content-Type": "application/json; charset=UTF-8",
									"Authorization": uni.getStorageSync('token')
								},
								success: (uploadFileRes) => {
									uni.hideLoading()
									let imgRes = JSON.parse(uploadFileRes.data).data;
									console.log('uploadFileRes.data', uploadFileRes);
									console.log('imgRes', imgRes);
									// type 1封面图 2详情图片
									if (type == 1) {
										that.imgList.push(imgRes)
									} else {
										that.imgList2.push(imgRes)
									}
									console.log('uploadGenjin', that.imgList);
								},
								fail: function(err) {
									uni.hideLoading()
									console.log('chooseImageErr', err);
								}
							});
						}
					},
					fail: function(err) {
						uni.hideLoading()
						console.log('chooseImageErr', err);
					}
				});
			},
			del(index, type) {
				// type 1封面图 2详情图片
				let list = type == 1 ? this.imgList : this.imgList2
				var arr = list.map((item, sub) => {
					if (index == sub) {
						list.splice(sub, 1);
					}
				})
			},
			submit() {
				let that = this
				// currentTab 0盲盒 1卡券
				if (this.imgList.length <= 0 || this.imgList2.length <= 0) {
					this.$toast('请选择图片上传')
					return
				}
				if ((new Date(this.info.expiredTime).getTime()) <= (new Date().getTime())) {
					// console.log('选择时间new Date(this.date).getTime()', new Date(this.date).getTime());
					// console.log('当前时间', new Date().getTime());
					this.$toast('截止日期不能小于当前日期时间')
					return
				}

				let coverImg = this.imgList.length == 1 ? this.imgList[0] : this.imgList.join(",")
				let detailImg = this.imgList2.length == 1 ? this.imgList2[0] : this.imgList2.join(",")
				// let prepayPrice = Number(this.info.hairNum * '单个盲盒价格（接口查）')
				let prepayPrice = Number(this.info.hairNum * 4)
				let info = {
					...this.info,
					type: this.currentTab,
					coverImg,
					detailImg,
					prepayPrice,
					payType: this.activeprice,
					auditStatus: 0
				}
				console.log('info', info);
				this.$http(this.$api.business.commodityEdit, info).then(res => {
					if (res.code != 200) {
						this.$toast(res.msg)
						return
					}
					this.$toast('提交成功')
					setTimeout(() => {
						uni.navigateBack()
					}, 600);
					// if (this.activeprice == 0) {
					// 	this.$toast('支付成功')
					// 	setTimeout(() => {
					// 		uni.navigateBack()
					// 	}, 600);
					// } else {
					// 	let data = res.data
					// 	uni.requestPayment({
					// 		provider: data.provider, //固定
					// 		timeStamp: data.timeStamp,
					// 		nonceStr: data.nonceStr,
					// 		package: data.packageVal,
					// 		signType: data.signType,
					// 		paySign: data.paySign,
					// 		success: function(response) {
					// 			console.log('success:' + JSON.stringify(response));
					// 			that.$toast('提交成功')
					// 			setTimeout(() => {
					// 				uni.navigateBack()
					// 			}, 600);
					// 		},
					// 		fail: function(err) {
					// 			console.log('fail:' + JSON.stringify(err));
					// 			if (err.errMsg == "requestPayment:fail cancel") {
					// 				that.$toast('支付已取消')
					// 			} else {
					// 				that.$toast(err.errMsg)
					// 			}

					// 		}
					// 	});
					// }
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
	.failText {
		min-height: 80rpx;
		background: #f09072;
		padding: 0 24rpx;
		box-sizing: border-box;
		color: #ffffff;
		font-size: 30rpx;
	}

	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		margin: 24rpx;
		padding: 24rpx 24rpx 1rpx;
		box-sizing: border-box;

		.tiptext {
			font-size: 30rpx;
			font-family: PingFang SC, PingFang SC-Medium;
			font-weight: 500;
			color: #333333;
			margin-bottom: 24rpx;
		}

		.line {
			margin: 30rpx 0;
			height: 2rpx;
			background: #ededed;
		}

		.dw {
			position: absolute;
			right: 44rpx;
		}

		.input1 {
			.input1-tip {
				width: 150rpx;
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				// margin-right: 114rpx;
			}

			.input1-con {
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Regular;
				font-weight: 400;
				color: #999999;
			}

			image {
				width: 42rpx;
				height: 42rpx;
			}

			.input1-tip2 {
				width: 150rpx;
				font-size: 30rpx;
				font-family: PingFang SC, PingFang SC-Medium;
				font-weight: 500;
				color: #333333;
				// margin-right: 54rpx;
			}
		}

		.ImgContain {
			// margin: 0 24rpx;
			width: 100%;
			display: flex;
			justify-content: flex-start;
			flex-wrap: wrap;

			.sexbox {
				display: flex;
				margin-right: 96rpx;

				image {
					width: 42rpx;
					height: 42rpx;
					margin-right: 24rpx;
				}
			}

			.loopImg {
				position: relative;
				width: 204rpx;
				height: 202rpx;
				margin-right: 16rpx;
				margin-bottom: 22rpx;

				.imgcon {
					width: 204rpx;
					height: 202rpx;
					border-radius: 6rpx;


					.add:nth-of-type(3n+0) {

						margin-right: 0;

					}
				}

				.close {
					position: absolute;
					top: 0;
					right: 0;
					width: 34rpx;
					height: 32rpx;
					z-index: 10;
				}
			}

			.loopImg:nth-child(3n) {

				margin-right: 0;

			}

			.add {
				width: 204rpx;
				height: 202rpx;
			}

		}

		.ImgContain1 {
			.sexbox {
				display: flex;
				margin-right: 96rpx;
				margin-bottom: 24rpx;

				image {
					width: 42rpx;
					height: 42rpx;
					margin-right: 24rpx;
				}
			}
		}
	}

	.btn {
		margin: 4rpx 24rpx;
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
</style>