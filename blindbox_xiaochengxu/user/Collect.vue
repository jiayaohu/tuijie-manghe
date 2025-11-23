<template>
    <navbar back :title="'收藏'" @onBack="goBack"></navbar>
    <view class="contain">
        <view class="shopList" v-for="item, index in list" @click="$nav('/user/store/store?busId=' + item.releId)">
            <image class="showImg" :src="$imgRoute + (item.coverImgList.length ? item.coverImgList[0] : '')" mode="" />
            <view class="title flex">
                <view>{{ item.businessName }}</view>
                <view>{{ item.businessAddress }}</view>
            </view>
            <image class="sc" @click.stop.prevent="sc_submit(item.releId)" :src="imgUrl + '21_active.png'" mode="" />
            <!-- <image class="sc" :src="imgUrl + '21.png'" mode="" /> -->
        </view>
        <view v-if="!list.length" style="text-align: center;margin-top: 100rpx;">暂无数据</view>




    </view>
</template>

<script>
export default {
    data() {
        return {
            imgUrl: this.$imgUrl,
            count: 5,
            list: [],
            pageNum: 1,
            pageSize: 10,

        };
    },
    onLoad(options) {
        this.init()
    },
    onReachBottom() {
        this.pageNum++
        this.init()
        console.log('触底');
    },
    methods: {
        init() {
            this.$http(this.$api.yonghu.collectlist, { pageNum: this.pageNum, pageSize: this.pageSize }).then(res => {
                this.total = res.data.total
                if (res.data.rows.length > 0) {
                    this.list = [...this.list, ...res.data.rows]
                } else {
                    this.pageNum--
                }

            })
            // 
        },
        goBack() {
            uni.navigateBack({
                delta: 1
            })
        },
        sc_submit(id) {
            // this.$http(this.$api.yonghu.collectdel, {releId:id}).then(res => {
						

            //     this.pageNum = 1
            //     this.list= []
            //     this.init()


            // })
            this.$http(this.$api.yonghu.collect, { releId: id }).then(res => {
				this.$toast('取消收藏成功')
                this.pageNum=1
                this.list=[]
                this.init()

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
::v-deep .u-border {
    border: none;
    display: flex;
    justify-content: flex-end;
}

::v-deep .u-input__content__field-wrapper {
    text-align: right;
}

.contain {
    border-radius: 12rpx;
    padding: 24rpx;
    box-sizing: border-box;

    .mg24 {
        margin: 24rpx;
    }

    .shopList {
        background: #ffffff;
        border-radius: 12rpx;
        padding: 24rpx;
        position: relative;
        display: flex;
        align-items: center;
        margin-bottom: 24rpx;

        .showImg {
            width: 220rpx;
            height: 220rpx;
            border-radius: 10rpx;
        }

        .title {
            flex-direction: column;
            justify-content: space-between;
            margin-left: 24rpx;

            view:nth-child(1) {
                font-size: 36rpx;
                font-family: PingFang SC, PingFang SC-Semibold;
                font-weight: 600;
                text-align: left;
                color: #333333;
            }

            view:nth-child(2) {
                width: 410rpx;
                height: 80rpx;
                font-size: 28rpx;
                font-family: PingFang SC, PingFang SC-Regular;
                font-weight: 400;
                text-align: left;
                color: #666666;
                -webkit-line-clamp: 2;
                display: -webkit-box;
                -webkit-box-orient: vertical;
                overflow: hidden;
                text-overflow: ellipsis;
                margin-top: 44rpx;
            }

        }

        .sc {
            width: 42rpx;
            height: 42rpx;
            position: absolute;
            right: 24rpx;
            top: 24rpx;
        }

    }


}
</style>