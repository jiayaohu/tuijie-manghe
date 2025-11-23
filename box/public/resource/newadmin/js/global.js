// var sliderNavCoo = getCookie('sliderNav'),sliderShowB = false;
// $(window).on('resize',function(){
// 	onLoadfn(true)
// })

// var slidersmall=getCookie('slidersmall')
// console.log(slidersmall)
// console.log(sliderNavCoo)

// if (slidersmall!=null && slidersmall!="") {
// 	 if(sliderNavCoo=='small' && slidersmall != 'navw'){
// 		console.log('ewewe')
// 		sliderShowB = true;
// 		onLoadfn();
// 	}else if (sliderNavCoo=='small' && slidersmall == 'navw') {
// 		console.log('ewewe2')
// 		sliderShowB = false;
// 		onLoadfn(true);
// 	}
// }else{
// 	sliderShowB = true;
// 	onLoadfn();
// }

// /*左侧导航样式*/
// $(".nav-scroll").niceScroll({
// 	cursorcolor:"#600405",
// 	cursoropacitymax:.6,
// 	touchbehavior:false,
// 	cursorwidth:"5px",
// 	cursorborder:"0",
// 	isfixed:true,
// 	autohidemode:'scroll',
// 	iframeautoresize:false,
// 	cursorborderradius:"5px"  ,
// 	classed:'navscroll',
// 	zoom:true
// });
// function getCookie(c_name)
// {
// 	if (document.cookie.length>0){
// 	  	c_start=document.cookie.indexOf(c_name + "=")
// 		if (c_start!=-1){ 
// 			c_start=c_start + c_name.length+1 
// 			c_end=document.cookie.indexOf(";",c_start)
// 			if (c_end==-1) c_end=document.cookie.length
// 			return unescape(document.cookie.substring(c_start,c_end))
// 		} 
// 	}
// 	return ""
// }

// function setCookie(c_name,value,expiredays){
// 	var exdate=new Date()
// 	exdate.setDate(exdate.getDate()+expiredays)
// 	document.cookie=(c_name+ "=" +escape(value)+
// 	((expiredays==null) ? "" : ";expires="+exdate.toGMTString())+";path=/");
// }

// $(".nav-scroll").getNiceScroll().hide();

// function onLoadfn(b){

// 	$(".sidebar-collapse").css('height',$(window).height()-90 + 'px')
// 	if( $(".main_box").length ){
// 		$(".main_box ").css('height',$(window).height()-$(".main_box").offset().top-10 + 'px');
// 	}

// 	$(".nav-scroll").getNiceScroll().hide();
// 	setTimeout(function(){
// 		$(".nav-scroll").getNiceScroll().resize().show();
// 	},300)

// 	var wW = $(window).width()
// 	console.log(wW)
// 	$(".navscroll").css('z-index','1000')
// 	if(wW >= 1600){
// 		setCookie('sliderNav','big',365)
// 		$('.warpbox').removeClass('with-summary showslider navw')
// 	}else{
// 		setCookie('sliderNav','small',365)
// 		if(b){
// 			$('.warpbox').addClass('with-summary navw').removeClass('showslider')
// 		}else{
// 			$('.warpbox').addClass('with-summary showslider').removeClass('navw')
// 		}
// 		//$(".nav .active").removeClass('active').find('.up').removeClass('up').end().find(".show").removeClass('show').end().find('ul').hide();
// 	}

// 	sliderNavCoo = getCookie('sliderNav');
// }

$(function(){
	// var classNavTimer = setTimeout(function(){
	// 	if ($('.warpbox').hasClass('with-summary') && $('.warpbox').hasClass('showslider')) {
	// 		//$(".navbar-r").trigger('click')
	// 	}
	// },3500);
	// var $warpbox = $('.warpbox')
	// var loadNavB = true;

	// setTimeout(function(){
	// 	$(".nav-scroll").getNiceScroll().resize().show();
	// },30);
	// setTimeout(function(){
	// 	$(".nav-scroll").scrollTop(getCookie('sliderScrolltop')||0);
	// },40)
	// $(".nav-scroll").scroll(function(){
	// 	setCookie('sliderScrolltop',$(this).scrollTop(),365)
	// })
	// $(".le_slid").on('click',function(e){
	// 	e.stopPropagation();
	// }).on('mouseenter',function(){
	// 	clearTimeout(classNavTimer)
	// }).on('mouseleave',function(){
	// 	clearTimeout(classNavTimer)
	// 	classNavTimer = setTimeout(function(){
	// 		if ($('.warpbox').hasClass('with-summary') && $('.warpbox').hasClass('showslider')) {
	// 			$(".navbar-r").trigger('click')
	// 		}
	// 	},2500);
	// });

	// $(".with-summary .navbtn").on('click',function(){
	// 	$('.warpbox').toggleClass('showslider').toggleClass('navw')
	// 	$(".nav-scroll").getNiceScroll().resize().hide();
	// 	setTimeout(function(){
	// 		$(".nav-scroll").getNiceScroll().resize().show();
	// 	},340)
	// });

	// $(".navbar-r").on('click',function(e){
	// 	clearTimeout(classNavTimer)
	// 	$('.warpbox').toggleClass('showslider').toggleClass('navw');
	// 	if ($('.warpbox').hasClass('navw')) {
	// 		console.log('navw')
	// 		setCookie('slidersmall','navw',365)
	// 	}else if($('.warpbox').hasClass('showslider')){
	// 		console.log('showslider')
	// 		setCookie('slidersmall','showslider',365)
	// 	}
	// 	$(".nav-scroll").getNiceScroll().resize().hide();
	// 	setTimeout(function(){
	// 		$(".nav-scroll").getNiceScroll().resize().show();
	// 	},340)
	// 	$(".le_slid").find('ul:not(.nav)').hide().end().find('.up').removeClass('up').end().find('.show').removeClass('show').end().find('.active').removeClass('active')
		
	// });

	// $(document).on('click',function(){
	// 	if ($warpbox.hasClass('with-summary') && $warpbox.hasClass('showslider')) {
	// 		$(".navbar-r").trigger('click')
	// 	}
	// })

	// $(".nav-t").on('click',function(e){
	// 	var _this = $(this);
	// 	if($(this).next().length==0){
	// 		setCookie('slidersmall','showslider',365)
	// 		return;
	// 	}
	// 	// $(".navscroll").scrollTop(1000)
	// 	if( $(".warpbox").hasClass('with-summary') && $(".warpbox").hasClass('navw')){
	// 		$(".navbar-r").trigger('click');
	// 	}
	// 	var _item = $(this);
	// 	var _oLi = _item.parent();
	// 	var _icon = _item.children('.icon-you')
	// 	_item.next('ul').slideToggle(100);
	// 	setTimeout(function(){
	// 		$(".nav-scroll").getNiceScroll().resize()
	// 	},340)
	// 	if(_oLi.siblings('li.active').find('ul').length){
	// 		_oLi.siblings('li.active').children('.nav-t').trigger('click')
	// 	}else{
	// 		_oLi.siblings('li.active').removeClass('active')
	// 	}

	// 	if(_oLi.siblings('li.show').find('ul').length){
	// 		_oLi.siblings('li.show').children('.nav-t').trigger('click')
	// 	}else{
	// 		_oLi.siblings('li.show').removeClass('show')
	// 	}


	// 	if(_icon.hasClass('nav-up-2')){
	// 		_item.parent().toggleClass('show')

	// 	}
	// 	if(_icon.hasClass('nav-up')){
	// 		_oLi.toggleClass('active')
	// 		_oLi.find('li.show').find('.nav-t').trigger('click')
	// 	}
	// });

	// var DJcurrentnav = $(".nav li.current")
	// var DJtopCurNav = $(".nav li.cur")
	// DJtopCurNav.addClass('active')
	// DJcurrentnav.children('a.nav-t').addClass('chil')

	// function curNav(){
	// 	//if( !$(".warpbox").hasClass('with-summary')){
	// 		if(DJtopCurNav.children('ul').length){
	// 			DJtopCurNav.children('ul').show();
	// 		}
	// 		if(DJcurrentnav.parent().css('display') == 'none'){
	// 			DJcurrentnav.parent().show().parent().addClass('show')
	// 		}
	// 	//}
	// }
	// //if(sliderNavCoo == 'big' || sliderShowB){
	// if(sliderNavCoo == 'big' || (slidersmall != 'navw' || slidersmall=='')){
	// 	curNav();
	// }

	$(".tab a").on("click",function(){
		var _this = $(this);
		_this.addClass("cur").siblings("a").removeClass("cur");
		var paretn = _this.parents(".tabbox");
		if(paretn){
			paretn.find(".cont").eq(_this.index()).addClass("show").siblings(".cont").removeClass("show")
		}

	})

	$(document).on("mouseenter",".hov",function(){
		$(this).addClass("hover")
	}).on('mouseleave','.hov',function(){
		$(this).removeClass("hover")
	});

	//打开modal
	$('*[data-toggle="modal"]').on('click',function(){
		if ($(this).data('role') == 'personnel-selector') {
			return;
		}

		var dataRel = $(this).data('modal')
		var modal = $('.modal[data-id="'+dataRel+'"]');//.addClass('show')

		modal.modalbox('show')
	});

	//单选
	// $("label.radio-label").each(function(index,item){
	// 	$(document).on('click',item,function () {
	// 		if (!$(this).hasClass('on')) {
	// 			$(this).addClass('on').siblings('.radio-label').removeClass('on')
	// 		}
	// 	});
	// });
	$(document).on('click',"label.radio-label",function () {
		if (!$(this).hasClass('on')) {
			$(this).addClass('on').siblings('.radio-label').removeClass('on')
		}
	})
	//多选
	// $("label.checkbox-label").each(function(index,item){
	// 	$(item).on('click',function () {
	// 		var inp = $(this).find('input')
	// 		var parent = $(this)
	// 		if (!parent.hasClass('on')) {
	// 			inp.prop('checked',true)
	// 			parent.addClass('on')
	// 		}else{
	// 			inp.prop('checked',false)
	// 			parent.removeClass('on')
	// 		}
	// 	})
	// });

	$(document).on('change','.checkbox-label input[type="checkbox"]',function(){
		var _this = $(this)
		console.log(_this.prop('checked'))
		if (_this.prop('checked') ) {
			_this.parent().addClass('on')
		}else{
			_this.parent().removeClass('on')
		}
	})
	// $(document).on('change',"label.checkbox-label input[type='checkbox']",function () {
	// 	var eachs = $(this).parents('.checkbox').find('label');
	// 	var inp = $(this)
	// 	var parent = $(this).parent()
	// 	if (!parent.hasClass('on')) {
	// 		inp.prop('checked',true)
	// 		parent.addClass('on')
	// 	}else{
	// 		inp.prop('checked',false)
	// 		parent.removeClass('on')
	// 	}
	// 	var vals = []
	// 	eachs.each(function(index,item){
	// 		var _self = $(item).find('input')
	// 		if(_self.prop('checked')){
	// 			vals.push({val:_self.val(),id:_self.attr('id')})
	// 		}
	// 	})

	// 	return vals;
	// });


	//每日学习关闭
	$(".everyDay span").on('click',function(){
		$(".everyDay").hide();
	});

});

$.DJ = {
	tipZindex:9999,
	tips:function(options){
		if(typeof options === 'object' || !options){
			var defaults = {
				'title':'提示',
				'buttons':null
			}

			var setting = $.extend(defaults,options);
			var buttonshtm = '';
			if(typeof setting.buttons === 'object' || !setting.buttons){
				for(key in setting.buttons){
					var obj = setting.buttons[key];
					var classed = obj.classed ? obj.classed : '';
					buttonshtm += '<button class="btn ' + classed + '" data-action="'+key+'">'+ obj.name +'</button>'
				}
			}
			var html = '<div class="tipbox" style="z-index:'+$.DJ.tipZindex+'">'+
				'<div class="info"><a href="javascript:;" class="close"></a><p><span>'+setting.title+'</span> </p> <div class="text-center btns">'+ buttonshtm +' </div></div>'+
				'</div>'

			$('body').append(html);

			var _self = $('.tipbox');
			if(buttonshtm.length>0){
				_self.find('.btns button').each(function(index,item){
					var action = setting.buttons[$(item).data('action')].action;
					$(item).on('click',action)
				});
			}
			var wh = $(window).height();
			_self.find('.info').animate({
				'margin-top':(wh-_self.find('.info').outerHeight())/2+'px'
			},200)
			_self.find('.close').on('click',function(){
				_self.find('.info').animate({
					'margin-top':0
				},200,function(){
					_self.remove();
				})
			});
			_self.on('click',function(e){
				_self.find('.close').trigger('click')
				e.stopPropagation();
			})
			_self.find('.info').on('click',function(e){
				e.stopPropagation();
			})
		}else if(options == 'close'){
			$('.tipbox').find('.close').trigger('click')
		}
		return this;
	},
	notice_modal:function(options){
		if(typeof options === 'object' || !options){
			var defaults = {
				elem:'',
				elembtn:'',
				left:'',
				top:'20'
			}

			var setting = $.extend(defaults,options);
			var _self = $(setting.elem);
			var _btn = $(setting.elembtn)
			if(setting.left == ''){
				setting.left = $(setting.elembtn).offset().left + $(setting.elembtn).outerWidth()/2 - 250
			}
			$('.modalfull').each(function(index,item){
				if ($(item).css('display') == 'block') {
					$(item).css('display','none');
				}
			})
			_self.fadeToggle('fast').find('.info').css({
				'left':parseInt(setting.left) +'px',
				'top':parseInt(setting.top)+'px'
			});

			_self.on('click',function(e){
				_self.fadeOut(100)
				e.stopPropagation();
			});

			_self.find('.m_close').on('click',function(e){
				_self.fadeOut(100)
			});

			_self.find('.info').on('click',function(e){
				e.stopPropagation();
			});
			if(_self.css('display') == 'block'){
				setting.outfn && setting.outfn(_self);
			}

		}else if(options=='close'){
			$('.modalfull').each(function(index,item){
				if ($(item).css('display') == 'block') {
					$(item).css('display','none');
				}
			})
		}
		return this;
	},
	talkings:function(starttime,obj){
	    $.DJ.setTime(starttime,obj)
	    var timer = setInterval(function () {
	      starttime-=1000
	      $.DJ.setTime(starttime,obj)
	      if (starttime ==0) {
	        clearInterval(timer)
	      }
	    }, 1000);
	},
	setTime:function(time,obj){
		console.log(time)
	    var day = parseInt(time / 1000 / 60 / 60 / 24);
	    var hour = parseInt(time / 1000 / 60 / 60 % 24);
	    var minute = parseInt(time / 1000 / 60 % 60);
	    var seconds = parseInt(time / 1000 % 60);
	    $(obj).html(  $.DJ.to0(hour)+ ":" + $.DJ.to0(minute) + ":" + $.DJ.to0(seconds) );
	},
	to0:function(n){
	    return n>9?n:'0'+''+n
	  }
}
//提示
function tips(options) {
	var defaults = {
		'title':'提示',
		'buttons':null
	}

	var setting = $.extend(defaults,options);
	var buttonshtm = '';
	if(typeof setting.buttons === 'object' || !setting.buttons){
		for(key in setting.buttons){
			var obj = setting.buttons[key];
			var classed = obj.classed ? obj.classed : '';
			buttonshtm += '<button class="btn ' + classed + '" data-action="'+key+'">'+ obj.name +'</button>'
		}
	}
	var html = '<div class="tipbox" style="z-index:'+$.DJ.tipZindex+'">'+
		'<div class="info"><a href="javascript:;" class="close"></a><p><span>'+setting.title+'</span> </p> <div class="text-center btns">'+ buttonshtm +' </div></div>'+
		'</div>'

	$('body').append(html);

	var _self = $('.tipbox');
	if(buttonshtm.length>0){
		_self.find('.btns button').each(function(index,item){
			var action = setting.buttons[$(item).data('action')].action;
			$(item).on('click',action)
		});
	}
	var wh = $(window).height();
	_self.find('.info').animate({
		'margin-top':(wh-_self.find('.info').outerHeight())/2+'px'
	},200)
	_self.find('.close').on('click',function(){
		_self.find('.info').animate({
			'margin-top':0
		},200,function(){
			_self.remove();
		})

	})
	_self.on('click',function(e){
		_self.find('.close').trigger('click')
		e.stopPropagation();
	})
	_self.find('.info').on('click',function(e){
		e.stopPropagation();
	})

}
function tipscolsed(){
	if($('.tipbox').length){
		$('.tipbox').find('.close').trigger('click')
	}
};

;(function($){

	var modaMethods = {
		zIndex:$.DJ.tipZindex,
		modalinit: function (options) {
			var _self = this;
			var _leLog = _self.find('.modal-dialog')
			var defaults = {
			};
			var options=$.extend({},defaults,options);
			_self.find('.modal-header').prepend('<a href="javascript:;" class="modal-close"></a>')
			if(options.classed || options.classed != ''){
				_leLog.addClass(options.classed);
			}
			if(options.css){
				_leLog.css(options.css)
			};
			_self.find(".modal-close").click(function () {

				$(".layui-laydate").each(function(index,item){
					var ar = $(item).css('position')
					if( ar == 'absolute' || ar == 'fixed'){
						$(item).remove();
					}
				});

				$('body').removeClass('overflow');
				_leLog.animate({'margin-top':'-100%'},150,function(){
					_self.removeClass('show');
				})
			})
			_leLog.on('click',function(e){
				e.stopPropagation();
			});
			_self.on("click",function(e){
				_self.find(".modal-close").trigger('click')
				e.stopPropagation();
			})

			return this;
		},
		show : function (fn) {
			_self = this;
			modaMethods.zIndex += 1;
			$.DJ.tipZindex = modaMethods.zIndex
			_self.addClass('show').css('z-index',modaMethods.zIndex);
			var wh = $(window).height();
			var modalh = _self.find('.modal-dialog').outerHeight();
			$('body').addClass('overflow');
			var mt = 20
			if(modalh<(wh-20)){
				mt = (wh-modalh)/2;
			}
			_self.find('.modal-dialog').animate({
				'margin-top':mt + 'px'
			},200);
			fn && fn(this);

			return this;
		},
		hide : function (fn) {
			this.find(".modal-close").trigger('click')
			fn && fn(this);
		},
		update : function (content) {
			// !!!
		}
	};

	$.fn.modalbox = function (method) {
		//alet(method)
		if (modaMethods[method]) {
			return modaMethods[method].apply(this, Array.prototype.slice.call(arguments, 1));
		} else if (typeof method === 'object' || !method) {
			return modaMethods.modalinit.apply(this, arguments);
		} else {
			$.error('Method' + method + 'does not exist on jQuery.tooltip');
		}
	};


	//轮播图
	$.fn.focusGraph = function (type) {
		var focusobj = $(this)
		//if(focusobj.length<=0)return;
		var sWidth = focusobj.width();
		var oChild = focusobj.find('ul li')
		var len = oChild.length;
		var $index = 0;
		this.picTimer = null;
		oChild.css({"width":focusobj.width()})
		var btn = "<div class='btnBg'></div><div class='focuslabels'>";
		for(var i=0; i < len; i++) {
			var tip = ""
			btn += "<span>"+tip+"</span>";
		}
		btn += "</div><div class='preNext pre'></div><div class='preNext next'></div>";
		focusobj.append(btn);
		//$("#focus .btnBg").css("opacity",0.5);

		var btns = focusobj.find(".focuslabels span")

		var showPics = function(index) {
			var nowLeft = -index * focusobj.width();
			focusobj.find("ul").stop(true,false).animate({"left":nowLeft},350);
			$(btns).eq(index).addClass('on').siblings().removeClass('on');
		};

		$(btns).each(function(index,item){
			$(item).mouseenter(function() {
				$index = index;
				showPics($index);
			});
		});
		$(btns).eq(0).trigger('mouseenter')

		focusobj.on('click','.pre',function(){
			$index--;
			if($index < 0) {$index = 0;}else{
				showPics($index);
			}
		})
		focusobj.on('click','.next',function(){

			$index++;
			if($index >= len) {$index = len-1;}else{
				showPics($index);
			}
		})
		//focusobj.find("ul").css("width",sWidth * (len));


		focusobj.mouseenter(function() {
			clearInterval(this.picTimer);
		}).mouseleave(function() {
			this.picTimer = setInterval(function() {
				$index++;
				if($index == len) {$index = 0;}
				showPics($index);
			},3000);
		}).trigger("mouseleave");
	};


	//问卷

	$.fn.questionnaire = function(){
		_self = $(this);
		var dataId = 0;
		var datas = {
			// [dataId]:{
			// 	id:dataId,
			// 	question:'',
			// 	answers:[
			// 		{
			// 			content:'',
			// 			cid:1
			// 		}
			// 	],
			// 	answerlen:0

			// }
		}
		var ceratebtn = _self.find('.addask');
		var createh = function (dataId){
			return '<div class="form-group row" data-askid="'+dataId+'">'+
				'<span class="col-2 control-label pr-0">问题'+dataId+'</span>'+
				'<div class="col-9">'+
				'<input type="text" class="form-control" name="quest" id="input_'+dataId+'">'+
				'</div>'+
				'<div class="col-1">'+
				'<a href="javascript:;" class="del" ><img src="images/removequest.png"></a>'+
				'</div>	'+
				'</div>'+
				'<div class="form-group row"  data-answerid="'+dataId+'">'+
				'<span class="col-2 control-label pr-0">答案</span>'+
				'<div class="col-10">'+
				'<div class="addque" data-addquebtn= "'+dataId+'">'+
				'<input type="text" class="form-control" placeholder="">'+
				'<a href="javascript:;"><img src="images/addquest.png"></a>'+
				'</div>'+
				'</div>'+
				'</div>'
		}
		var cerate_answerh = function(name,a_id,value){
			return  '<label class="radio-label" for="'+a_id+'">'+
				'<input type="radio" name="'+name+'" id="'+a_id+'" class="form-radio">'+value+
				'</label>'
		}

		//新建问答
		ceratebtn.on('click',function(){
			dataId++;
			datas[dataId]={
				id:dataId,
				question:'',
				answers:[],
				answerlen:0
			}
			_self.find('.add-group').before(createh(dataId));
		})

		ceratebtn.trigger('click')

		//添写答案

		_self.on('click','.addque a',function(){
			var addqueid = $(this).parent().data('addquebtn');
			var q_value = $(this).prev('input').val();
			datas[addqueid].answerlen += 1;
			if(q_value!=''){
				var j = {
					contents:q_value,
					name:"q_" + addqueid,
					cid:"q_" + addqueid + '_' + datas[addqueid].answerlen
				}
				datas[addqueid]['answers'].push(j)
				$(this).parent().before(cerate_answerh(j.name,j.cid,j.contents))
				$(this).prev('input').val('')
			}else{
				tips({
					title:'请填写内容再添加'
				})
			}
			//console.log(datas)
		})

		_self.on('blur','input[name="quest"]',function(){
			var _val = $(this).val();
			if(_val == '')return;
			var id = $(this).attr('id').substring(6)
			datas[id].question=_val
		})

		_self.on('click','.del',function(){
			var id = $(this).parents('.form-group').data('askid');
			// if(datas[id].question==''){
			// 	del(id);
			// }else{
			// 	tips({
			// 		title:'是否确定删除此问答',
			// 		buttons:{
			// 			confirm:function(){

			// 			},
			// 			cancel:function(){
			// 				alert(0)
			// 			}
			// 		}
			// 	})
			// }
			del(id);
		})

		function del(id){
			$('.form-group[data-askid="'+id+'"]').remove();
			$('div[data-answerid="'+id+'"]').remove();
			delete datas[id]
		}

	}
	var selMethods = {
		init:function(options){
			var setting = {
				width:'auto'
			}
			$.extend(setting,options);
			var _self = this;
			var $dt = _self.find('dt');
			var $dd = _self.find('dd');
			_self.css('width',parseInt(setting.width)+'px')
			$dt.on('click',function(e){
				e.stopPropagation();
				if(!_self.hasClass('show')){
					$(document).find(".selectbox2.show").removeClass('show').find('dd').slideUp(100)
				}
				_self.toggleClass('show')
				$dd.slideToggle(100);
			});

			$dd.on('click',function(e){
				e.stopPropagation();
			});

			$(document).on('click',function(){
				if(_self.hasClass('show')){
					$dt.on('click').trigger('click')
				}
			});
			return this;
		},
		hide:function(fn){
			var _self = this;
			setTimeout(function(){
				_self.find('dt').trigger('click')
				fn && fn(_self);
			},300);
			return false
		}

	}
	$.fn.DJselect2 = function(method){
		if (selMethods[method]) {
			return selMethods[method].apply(this, Array.prototype.slice.call(arguments, 1));
		} else if (typeof method === 'object' || !method) {
			return selMethods.init.apply(this, arguments);
		} else {
			$.error('Method' + method + 'does not exist on jQuery.tooltip');
		}
	}


})(window.jQuery);

function convertTimes( date ){
	var date = date.split('-');
	d = new Date();
	d.setFullYear(date[0]);
	d.setMonth(date[1]);
	d.setDate(date[2]);
	return Date.parse(d);
}


var keToolbar = {
	keB: true,
	init:function(){
		for (var i = 0; i < KindEditor.instances.length; i ++) {
			// 全屏和取消全屏会导致编辑器重新创建
			KindEditor.instances[i].afterCreate(function(){
				keToolbar.keB = !keToolbar.keB;
				keToolbar.createButton();
			})
		}
		keToolbar.createButton();
	},
	createButton:function() {
		$('.ke-toolbar').css({'padding-right':'120px','position':'relative'}).append('<button type="button" class="btn kebtn" style="position:absolute;right:0;top:0;font-family:\'微软雅黑\';font-size:12px;height:26px;line-height:26px;padding:0 8px;border-radius:0;">显示文字</button>');

		$('.kebtn').on('click',function(){
			if(keToolbar.keB){
				keToolbar.changeCN();
			}else{
				keToolbar.changeImg();
			}
		}).click();
	},
	changeImg:function(){
		$('.kebtn').html('显示文字')
		keToolbar.keB = true;
		$('.ke-toolbar').find('.ke-outline').each(function(index,item){
			$(item).find('.ke-toolbar-icon-url').css({
				'font-size': '0'
			});
		})
	},
	changeCN:function(){
		$('.kebtn').html('隐藏文字')
		keToolbar.keB = false;
		$('.ke-toolbar').find('.ke-outline').each(function(index,item){
			$(item).find('.ke-toolbar-icon-url').css({
				'font-size': '12px',
				'width': 'auto',
				'padding-left': '18px',
				'line-height': '16px',
				'height': '16px'
			});

			var barFont = $(item).attr('title');

			if(barFont.indexOf('(') != -1){
				barFont = barFont.substring(0,barFont.indexOf('('));
			}

			$(item).find('.ke-toolbar-icon-url').html(barFont);

		})
	}
}

//阿拉伯数字转换为简写汉字
function Arabia_To_Chinese(n) {
    var unit = "仟佰拾亿仟佰拾万仟佰拾元角分", str = "";
    n += "00";  
    var a = n.indexOf('-');
    if(a != -1){
        n = n.substring(1);
        var indexpoint = n.indexOf('.');  // 如果是小数，截取小数点前面的位数
        if (indexpoint >= 0){
            n = n.substring(0, indexpoint) + n.substr(indexpoint+1, 2);   // 若为小数，截取需要使用的unit单位
        }           
        unit = unit.substr(unit.length - n.length);  // 若为整数，截取需要使用的unit单位
        for (var i=0; i < n.length; i++){
            str += "零壹贰叁肆伍陆柒捌玖".charAt(n.charAt(i)) + unit.charAt(i);  //遍历转化为大写的数字
        }
        return "负数"+str.replace(/零(仟|佰|拾|角)/g, "零").replace(/(零)+/g, "零").replace(/零(万|亿|元)/g, "$1").replace(/(亿)万/g, "$1").replace(/^元零?|零分/g, "").replace(/元$/g, "元整").replace(/角$/g, "角整"); // 替换掉数字里面的零字符，得到结果
    }else{
        var indexpoint = n.indexOf('.');  // 如果是小数，截取小数点前面的位数
        if (indexpoint >= 0){
            n = n.substring(0, indexpoint) + n.substr(indexpoint+1, 2);   // 若为小数，截取需要使用的unit单位
        }       
        unit = unit.substr(unit.length - n.length);  // 若为整数，截取需要使用的unit单位
        for (var i=0; i < n.length; i++){
            str += "零壹贰叁肆伍陆柒捌玖".charAt(n.charAt(i)) + unit.charAt(i);  //遍历转化为大写的数字
        }
        return str.replace(/零(仟|佰|拾|角)/g, "零").replace(/(零)+/g, "零").replace(/零(万|亿|元)/g, "$1").replace(/(亿)万/g, "$1").replace(/^元零?|零分/g, "").replace(/元$/g, "元整").replace(/角$/g, "角整"); // 替换掉数字里面的零字符，得到结果
    }
}