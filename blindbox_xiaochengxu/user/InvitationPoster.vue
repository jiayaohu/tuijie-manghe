<template>
	<navbar back :title="'邀请海报'" @onBack="goBack"></navbar>
	<view class="contain">
		<canvas class="imgBox" canvas-id="firstCanvas" id="firstCanvas" @click="updown()"></canvas>
		<scroll-view scroll-x>
			<view style="white-space: nowrap;">
				<image class="lsit" @click="init(item,code)" v-for="item, index in list" :src="item" mode="" />
			</view>
		</scroll-view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgUrl: this.$imgUrl,
				count: 5,
				list: [],
				activeimg: '',
				avatar: '',
				code: '',

			};
		},
		onReachBottom() {
			console.log('触底');
		},
		onShow() {
			// wx.getSetting({
			// 	success(res) {
			// 		if (!res.authSetting['scope.writePhotosAlbum']) {
			// 			wx.authorize({
			// 				scope: 'scope.writePhotosAlbum',
			// 				success() {
			// 					// 用户已经同意保存到相册功能，后续调用 wx.saveImageToPhotosAlbum 接口不会弹窗询问
			// 				}
			// 			})
			// 		} else {
			// 		}
			// 	}
			// })
			uni.getSetting({
				success: (res) => {
					if (res.authSetting['scope.writePhotosAlbum']) {
						// 用户已经授权
						// this.saveImageToLocal();
					} else {
						// 用户未授权，调用授权接口
						this.requestAlbumAuth();
					}
				},
				fail: (error) => {
					console.error('获取用户设置失败', error);
				}
			});
			this.initlist()

		},
		methods: {
			requestAlbumAuth() {
				uni.authorize({
					scope: 'scope.writePhotosAlbum',
					success: () => {
						// 用户同意授权
						// this.saveImageToLocal();
					},
					fail: (error) => {
						// 用户拒绝授权或其他原因导致授权失败
						console.error('授权失败', error);
						uni.showToast({
							title: '未授权无法保存图片',
							icon: 'none',
							duration: 2000
						});
					}
				});
			},
			updown() {
				let that = this
				uni.showLoading({
					title: '保存中请勿操作！',
					mask: true
				})
				console.log(this.$imgUrl + this.img)
				uni.canvasToTempFilePath({
					x: 0,
					y: 0,
					width: 351,
					height: 554,
					canvasId: 'firstCanvas',
					success: res => {
						uni.saveImageToPhotosAlbum({
							filePath: res.tempFilePath,
							success() {
								uni.hideLoading()
								uni.showToast({
									position: "center",
									icon: "none",
									title: "图片保存成功，请到手机相册查看"
								})
							},
							fail(e) {
								uni.hideLoading()

								uni.showModal({
									content: '取消保存',
									showCancel: false
								});
							}
						})
					}

				});

			},
			initlist() {
				let that = this
				this.avatar = this.$imgRoute + uni.getStorageSync('userInfo').avatar


				// this.$http(this.$api.yonghu.getCode, {}).then(res => {
				//   this.code="data:image/png;base64,"+uni.arrayBufferToBase64(res)
				//   console.log(this.code,'二维码');

				// })

				that.$http(that.$api.yonghu.posterspostersList, {}).then(res => {
					that.list = res.data.map(item => {
						return that.$imgRoute + item
					})
					uni.request({
						url: that.$rootUrl + '/api/posters/getCode',
						header: {
							"Authorization": 'Bearer ' + uni.getStorageSync('token')
						},
						responseType: 'arraybuffer',
						success: (res) => {
							that.code = "data:image/png;base64," + uni.arrayBufferToBase64(res.data);
							let base64 = that.code.replace(/^data:image\/\w+;base64,/, "");
							let filePath = wx.env.USER_DATA_PATH + '/hym_pay_qrcode.png';
							uni.getFileSystemManager().writeFile({
								filePath: filePath,
								data: base64,
								encoding: 'base64',
								success: writeFileRes => { // 将参数名修改为 writeFileRes
									console.log(filePath, 'filePath')
									that.code = filePath
									that.init(that.list[0], filePath)
								},
								fail: err => {
									console.log(err)
								}


							});
						}
					});

				})
				// 
			},
			init(img, code) {
				console.log('init打印-----------', img, code);
				this.$toast('正在绘画')
				let ctx = uni.createCanvasContext('firstCanvas');
				let that = this
				uni.downloadFile({
					url: this.$imgUrl + 'sharbj.png',
					success(res) {
						console.log(res.tempFilePath);
						uni.downloadFile({
							url: img,
							success(res1) {
								uni.downloadFile({
									url: that.avatar,
									success(res2) {
										// uni.hideLoading();
										ctx.drawImage(res1.tempFilePath, 0, 0, 375, 554)
										ctx.save()
										// ctx.setGlobalAlpha(0.6)
										ctx.setFillStyle('#fff')
										ctx.fillRect(108, 389, 156, 156)
										ctx.arc(108, 389, 156, 0, 2 * Math.PI);
										ctx.clip(); // 创建剪切区域
										// ctx.drawImage(res.tempFilePath, 98, 389, 156,
										//     156)
										ctx.restore();
										let text = uni.getStorageSync('userInfo').userName
										if (text.length > 4) {
											text = text.substring(0, 4) + '...'
										}
										ctx.setFontSize(12)
										ctx.setFillStyle('#333')
										ctx.fillText(text, 181, 420)
										ctx.save() // 保存当前ctx的状态
										ctx.beginPath();
										ctx.arc(148, 415, 20, 0, 2 * Math.PI);
										ctx.clip(); // 创建剪切区域
										// 在剪切区域内绘制图片
										ctx.drawImage(res2.tempFilePath, 128, 390, 45, 45);
										ctx.restore(); // 恢复之前保存的绘图上下文
										ctx.drawImage(code, 145, 448, 83, 83);
										ctx.draw()
									}
								});


							}
						});

					}
				});

			},
			goBack() {
				uni.navigateBack({
					delta: 1
				})
			},
			sc_submit() {
				console.log('收藏');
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
	::v-deep .u-border {
		border: none;
		display: flex;
		justify-content: flex-end;
	}

	::v-deep .u-input__content__field-wrapper {
		text-align: right;
	}

	.contain {
		background: #ffffff;
		border-radius: 12rpx;
		padding: 24rpx;
		box-sizing: border-box;

		.mg24 {
			margin: 24rpx;
		}

		#firstCanvas {
			width: 702rpx;
			height: 1108rpx;
			margin-bottom: 24rpx;
		}

		.lsit {
			width: 218rpx;
			height: 236rpx;
			margin-right: 24rpx;
		}



	}
</style>