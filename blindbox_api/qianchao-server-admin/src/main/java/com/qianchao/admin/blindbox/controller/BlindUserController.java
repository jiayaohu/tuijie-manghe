package com.qianchao.admin.blindbox.controller;


import cn.binarywang.wx.miniapp.api.WxMaService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.qianchao.admin.blindbox.param.BlindUserPageParam;
import com.qianchao.admin.blindbox.vo.BlindUserPageVO;
import com.qianchao.admin.blindbox.vo.BlindUserVO;
import com.qianchao.blindbox.domain.BlindCommission;
import com.qianchao.blindbox.domain.BlindUser;
import com.qianchao.blindbox.mapper.BlindCommissionMapper;
import com.qianchao.blindbox.service.IBlindUserService;
import com.qianchao.common.annotation.Log;
import com.qianchao.common.core.domain.entity.SysUser;
import com.qianchao.common.core.domain.model.LoginUser;
import com.qianchao.common.enums.BusinessType;
import com.qianchao.common.exception.CustomException;
import com.qianchao.common.utils.DateUtils;
import com.qianchao.common.utils.SecurityUtils;
import com.qianchao.common.utils.StringUtils;
import com.qianchao.common.utils.bean.BeanUtils;
import com.qianchao.common.utils.result.code.BlindUserCode;
import com.qianchao.framework.web.service.TokenService;
import com.qianchao.framework.web.vo.ApiPage;
import com.qianchao.framework.web.vo.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;

@Api(tags = "用户管理")
@RestController
@RequestMapping("/api/user")
public class BlindUserController {

    @Autowired
    private IBlindUserService blindUserService;

    @Autowired
    private WxMaService wxMaService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private BlindCommissionMapper commissionMapper;

    @ApiOperation(value = "用户分页")
    // @PreAuthorize("@ss.hasPermi('blindbox:user:list')")
    @GetMapping("/list")
    public R<ApiPage<BlindUserPageVO>> list(@Validated BlindUserPageParam param) {
        BlindUser byId = blindUserService.getById(SecurityUtils.getUserId());
//        if (StringUtils.isNotNull(byId.getBrokerReleId()) || StringUtils.isNotNull(byId.getBusReleId())) {
//            throw new CustomException(BlindUserCode.NO_INQUIRE_ACCOUNT_PERMISSION);
//        }
        Page<BlindUser> page = blindUserService.lambdaQuery()
//                .like(StringUtils.isNotBlank(param.getUserName()), BlindUser::getUserName, param.getUserName())
//                .like(StringUtils.isNotBlank(param.getPhone()), BlindUser::getPhone, param.getPhone())
//                .like(StringUtils.isNotBlank(param.getAvatar()), BlindUser::getAvatar, param.getAvatar())
//                .eq(param.getSex() != null, BlindUser::getSex, param.getSex())
//                .like(StringUtils.isNotBlank(param.getBirthday()), BlindUser::getBirthday, param.getBirthday())
//                .like(StringUtils.isNotBlank(param.getOpenId()), BlindUser::getOpenId, param.getOpenId())
//                .like(StringUtils.isNotBlank(param.getUnionId()), BlindUser::getUnionId, param.getUnionId())
//                .eq(param.getUserType() != null, BlindUser::getUserType, param.getUserType())
//                .eq(param.getReleId() != null, BlindUser::getReleId, param.getReleId())
//                .eq(param.getRecId() != null, BlindUser::getRecId, param.getRecId())
                .eq(byId.getUserType().toString().contains("1"), BlindUser::getBusReleId, SecurityUtils.getUserId())
                .eq(byId.getUserType().toString().contains("2"), BlindUser::getBrokerReleId, SecurityUtils.getUserId())
                .orderByDesc(BlindUser::getCreatedAt)
                .page(new Page<>(param.getPageNum(), param.getPageSize()));

        page.getRecords().forEach(item ->{
            BigDecimal reduce = commissionMapper.selectList(new LambdaQueryWrapper<BlindCommission>().eq(BlindCommission::getUserId, item.getId()).eq(BlindCommission::getUserType, 2).ne(BlindCommission::getType, 3)).stream().map(BlindCommission::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
            item.setBrokerSumPrice(reduce);
        });
        return R.page(page, BlindUserPageVO.class);
    }

    @ApiOperation(value = "用户新增")
    // @PreAuthorize("@ss.hasPermi('blindbox:user:add')")
    @Log(title = "用户", businessType = BusinessType.INSERT)
    @PostMapping
    @Transactional(rollbackFor = CustomException.class)
    public R add(@Validated @RequestBody BlindUserVO vo) {
        if (StringUtils.isEmpty(vo.getPhone())) {
            throw new CustomException(BlindUserCode.PHONE_IS_NULL);
        }
        if (StringUtils.isEmpty(vo.getUserName())) {
            throw new CustomException(BlindUserCode.NAME_IS_NULL);
        }
        BlindUser user = blindUserService.getOne(new LambdaQueryWrapper<BlindUser>().eq(BlindUser::getPhone,vo.getPhone()));
        BlindUser byId = blindUserService.getById(SecurityUtils.getUserId());

        if(vo.getPhone().equals(byId.getPhone())){
            throw new CustomException(BlindUserCode.PHONE_IS_EXIST);
        }


        BlindUser blindUser = BeanUtils.copy(vo, BlindUser.class);

        if ((byId.getUserType().toString().contains("2") && byId.getBrokerReleId() != 0) || byId.getUserType().toString().contains("1") && byId.getBusReleId() != 0) {
            throw new CustomException(BlindUserCode.NO_ADD_USER_PERMISSION);
        }
        if (byId.getUserType().toString().contains("1")){
            blindUser.setReleId(byId.getReleId());
            blindUser.setBusReleId(byId.getId());
        }
        if (byId.getUserType().toString().contains("2")){
            blindUser.setBrokerReleId(byId.getId());
        }
        blindUser.setUserType(byId.getUserType());



        if (StringUtils.isNotNull(user)) {
            if(user.getUserType() > byId.getUserType()){
                throw new CustomException(BlindUserCode.PHONE_IS_EXIST);
            }
            Long userId = user.getId();
            //copy对象，删除之前的
            blindUser = BeanUtils.copy(user, blindUser);
            //保留之前的商家id、推荐人、身份、名称
            blindUser.setId(userId);
            blindUser.setReleId(byId.getReleId());
            blindUser.setUserType(byId.getUserType());
            blindUser.setUserName(user.getUserName());
            blindUser.setAvatar(user.getAvatar());
            blindUser.setRecId(user.getRecId());
            blindUser.setUpdateUserId(userId);
            blindUser.setUpdatedAt(DateUtils.getNowDate());
            blindUserService.removeById(user.getId());
        }

        blindUser.setCreateUserId(1L);
        blindUser.setCreatedAt(DateUtils.getNowDate());
        return blindUserService.save(blindUser) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户修改")
    // @PreAuthorize("@ss.hasPermi('blindbox:user:edit')")
    @Log(title = "用户", businessType = BusinessType.UPDATE)
    @PutMapping
    public R update(@Validated @RequestBody BlindUserVO vo) {
        BlindUser blindUser = BeanUtils.copy(vo, BlindUser.class);
        LoginUser loginUser = SecurityUtils.getLoginUser();
        SysUser user = loginUser.getUser();
        Long userId = loginUser.getUserId();
        if(StringUtils.isNotNull(blindUser.getId())){
            userId = blindUser.getId();
        }
        blindUser.setId(userId);
        if(StringUtils.isNotEmpty(blindUser.getBirthday())){
            BlindUser byId = blindUserService.getById(userId);
            if(StringUtils.isNotEmpty(byId.getBirthday())){
                throw new CustomException(BlindUserCode.USER_BIRTHDAY_PROHIBIT);
            }
            if(DateUtils.calculationBirthday(vo.getBirthday()) == 0){
                blindUser.setMhNumber(byId.getMhNumber() + 1);
            }
        }
        if(StringUtils.isNotEmpty(vo.getCode())){
            String phoneNumber = "";
            try {
                phoneNumber = wxMaService.getUserService().getPhoneNoInfo(vo.getCode()).getPhoneNumber();
            } catch (WxErrorException e) {
                throw new RuntimeException(e);
            }
            BlindUser onePhone = blindUserService.lambdaQuery().eq(BlindUser::getPhone, phoneNumber).one();

            if(vo.getRecId() != null){
                BlindUser byId = blindUserService.getById(vo.getRecId());
                byId.setMhNumber(byId.getMhNumber() + 1);
                blindUserService.updateById(byId);
            }
            if(StringUtils.isNotNull(onePhone)){
                BlindUser byId = blindUserService.getById(userId);
                //copy对象，删除之前的
                BlindUser copy = BeanUtils.copy(onePhone, byId);
                //保留之前的商家id、推荐人、身份、名称
                copy.setPhone(phoneNumber);
                copy.setId(userId);
                copy.setReleId(onePhone.getReleId());
                copy.setUserType(onePhone.getUserType());
                copy.setUserName(onePhone.getUserName());
                copy.setRecId(onePhone.getRecId());
                copy.setBrokerReleId(onePhone.getBrokerReleId());
                copy.setBusReleId(onePhone.getBusReleId());
                blindUserService.removeById(onePhone.getId());
                return blindUserService.updateById(copy) ? R.ok() : R.fail();
            }

            blindUser.setPhone(phoneNumber);
        }
        if(StringUtils.isNotNull(vo.getSex())){
            user.setSex(String.valueOf(vo.getSex()));
            loginUser.setUser(user);
        }
        tokenService.refreshToken(loginUser);
        return blindUserService.updateById(blindUser) ? R.ok() : R.fail();
    }

    @ApiOperation(value = "用户详情")
    @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Long")
    // @PreAuthorize("@ss.hasPermi('blindbox:user:query')")
    @GetMapping(value = "/{id}")
    public R<BlindUserVO> getInfo(@PathVariable("id") Long id) {
        BlindUser blindUser = blindUserService.getById(id);
        return R.ok(BeanUtils.copy(blindUser, BlindUserVO.class));
    }

    @ApiOperation(value = "用户删除")
    @ApiImplicitParam(name = "ids", value = "英文逗号分隔的主键ID", required = true, dataType = "Long")
    @PreAuthorize("@ss.hasPermi('blindbox:user:remove')")
    @Log(title = "用户", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public R remove(@PathVariable Long[] ids) {
        return blindUserService.removeBatchByIds(Arrays.asList(ids)) ? R.ok() : R.fail();
    }

    @PutMapping("/bindPhone")
    public R bindPhone(@Validated @RequestBody BlindUserVO vo) throws WxErrorException {
        String phoneNumber = String.valueOf(wxMaService.getUserService().getPhoneNoInfo("b4afe189665a01dec764e3ed79c96d2d1a69cca0461c210a6bc8b8c7e3f1f789"));
        return R.ok(phoneNumber);
    }
}
