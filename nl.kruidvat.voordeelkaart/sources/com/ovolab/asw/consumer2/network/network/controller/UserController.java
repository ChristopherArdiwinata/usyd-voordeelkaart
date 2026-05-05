package com.ovolab.asw.consumer2.network.network.controller;

import android.content.Context;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.order.UserGiftCard;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.Promotion;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.user.ActivatedOffersResponse;
import com.ovolab.asw.consumer2.network.model.user.AgeVerificationResponse;
import com.ovolab.asw.consumer2.network.model.user.BuyBoxOffer;
import com.ovolab.asw.consumer2.network.model.user.ChangePasswordWsDTO;
import com.ovolab.asw.consumer2.network.model.user.ChildrenList;
import com.ovolab.asw.consumer2.network.model.user.ClaimedPointsResponse;
import com.ovolab.asw.consumer2.network.model.user.CustomerAgreements;
import com.ovolab.asw.consumer2.network.model.user.DeactivateCustomerForm;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.model.user.UserOffer;
import com.ovolab.asw.consumer2.network.model.user.VipReward;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt;
import com.ovolab.asw.consumer2.network.services.FieldsRequested;
import com.ovolab.asw.consumer2.network.services.GiftCardStatusFilter;
import com.ovolab.asw.consumer2.network.services.UserService;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.StorageManager;
import gk0.y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import q30.b;
import z30.l;

/* JADX INFO: compiled from: UserController.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ<\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0087@¢\u0006\u0004\b\u0019\u0010\u001cJ<\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u001f\u0010\u001cJL\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b\u001f\u0010\u001aJD\u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u001f\u0010\"JD\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010#H\u0086@¢\u0006\u0004\b&\u0010'J\u0080\u0001\u00101\u001a$\u0012\u0006\b\u0001\u0012\u00020/\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020/0\u00180\u0017j\b\u0012\u0004\u0012\u00020/`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00122\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b1\u00102J<\u00104\u001a$\u0012\u0006\b\u0001\u0012\u000203\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002030\u00180\u0017j\b\u0012\u0004\u0012\u000203`02\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b4\u00105JD\u00107\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b7\u00108JD\u00109\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b9\u00108JD\u0010<\u001a$\u0012\u0006\b\u0001\u0012\u00020;\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020;0\u00180\u0017j\b\u0012\u0004\u0012\u00020;`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b<\u00108JN\u0010?\u001a6\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020>0=\u0012\u0014\b\u0001\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020>0=0\u00180\u0017j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0=`02\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b?\u00105JB\u0010A\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00180\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0005H\u0086@¢\u0006\u0004\bA\u0010BJ@\u0010C\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bC\u0010DJ,\u0010F\u001a\u0014\u0012\u0004\u0012\u00020E\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bF\u00105J@\u0010G\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bG\u0010DJ,\u0010H\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bH\u00105J,\u0010I\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bI\u00105J@\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bJ\u0010DJ@\u0010K\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bK\u0010DJ\u0015\u0010N\u001a\u00020\u00062\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ,\u0010Q\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bQ\u00105J6\u0010S\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010S\u001a\u00020RH\u0086@¢\u0006\u0004\bS\u0010TJ4\u0010V\u001a\u0014\u0012\u0004\u0012\u00020P\u0012\n\u0012\b\u0012\u0004\u0012\u00020P0\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010U\u001a\u00020PH\u0086@¢\u0006\u0004\bV\u0010WJ@\u0010X\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00180\u00172\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0014H\u0086@¢\u0006\u0004\bX\u0010YJL\u0010[\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010$\u001a\u00020#2\u0006\u0010Z\u001a\u00020\bH\u0086@¢\u0006\u0004\b[\u0010\\J\u0098\u0001\u0010a\u001ax\u0012\"\b\u0001\u0012\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_0^j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_``\u0012*\b\u0001\u0012&\u0012\"\b\u0001\u0012\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_0^j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_``0\u00180\u0017j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_0^j\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020_```02\u0006\u0010]\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020,H\u0086@¢\u0006\u0004\ba\u0010bJP\u0010d\u001a$\u0012\u0006\b\u0001\u0012\u00020c\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020c0\u00180\u0017j\b\u0012\u0004\u0012\u00020c`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0014H\u0086@¢\u0006\u0004\bd\u0010YJR\u0010h\u001a$\u0012\u0006\b\u0001\u0012\u00020g\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020g0\u00180\u0017j\b\u0012\u0004\u0012\u00020g`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020,2\n\b\u0002\u0010f\u001a\u0004\u0018\u00010eH\u0086@¢\u0006\u0004\bh\u0010iJD\u0010k\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bk\u00108JN\u0010m\u001a6\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020l0=\u0012\u0014\b\u0001\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020l0=0\u00180\u0017j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020l0=`02\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0086@¢\u0006\u0004\bm\u00105JD\u0010o\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010n\u001a\u00020lH\u0086@¢\u0006\u0004\bo\u0010pJD\u0010r\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010q\u001a\u00020\u0012H\u0086@¢\u0006\u0004\br\u00108JL\u0010v\u001a$\u0012\u0006\b\u0001\u0012\u00020t\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020t0\u00180\u0017j\b\u0012\u0004\u0012\u00020t`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010s\u001a\u00020#2\u0006\u0010u\u001a\u00020tH\u0086@¢\u0006\u0004\bv\u0010wJX\u0010x\u001a$\u0012\u0006\b\u0001\u0012\u00020\u0006\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0006`02\b\b\u0002\u0010\u0013\u001a\u00020\u00122\u0006\u0010s\u001a\u00020#2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0014H\u0086@¢\u0006\u0004\bx\u0010yR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010zR$\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010{R$\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010{R$\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010{R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010|R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010}¨\u0006~"}, d2 = {"Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "", "Lcom/ovolab/asw/consumer2/network/services/UserService;", "service", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "Ll30/j0;", "onCredentials", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "onUserUpdated", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "onTokenChanged", "Lkotlin/Function0;", "onInvalidateToken", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oAuthManager", "<init>", "(Lcom/ovolab/asw/consumer2/network/services/UserService;Lz30/l;Lz30/l;Lz30/l;Lz30/a;Lcom/ovolab/asw/consumer2/network/network/OAuthManager;)V", "", "userId", "", "fields", "password", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "changeLoginName", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newLoginName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newPassword", "oldPassword", "changePassword", "userName", "newPasswordCheck", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "updateInCrm", "updateFromCrm", "getUser", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "productCode", "cartId", "", "currentPage", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "pageSize", "sortOption", "Lcom/ovolab/asw/consumer2/network/model/user/BuyBoxOffer;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "getUserBuyBoxOffers", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "getUserOffers", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offerId", "setUserOffer", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activatePersonalOffer", "offerCode", "Lcom/ovolab/asw/consumer2/network/model/user/ActivatedOffersResponse;", "activatePersonalOfferReturningOffer", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "getDigitalSavingsAvailableOffers", "credentials", "registerUser", "(Ljava/util/Map;Lcom/ovolab/asw/consumer2/utils/Credentials;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUser", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse;", "verifyDateOfBirth", "updateUserPut", "deleteUser", "maskUser", "requestLoyaltyCard", "attachLoyaltyCard", "Landroid/content/Context;", "context", "logout", "(Landroid/content/Context;)V", "Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;", "getAgreements", "Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;", "deactivateCustomerForm", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/DeactivateCustomerForm;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "customerAgreements", "updateAgreements", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registrationOnOrderConfirm", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "user", "updatePhone", "(Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/user/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "codes", "Ljava/util/HashMap;", "Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "Lkotlin/collections/HashMap;", "getVipRewards", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/ClaimedPointsResponse;", "claimPoints", "Lcom/ovolab/asw/consumer2/network/services/GiftCardStatusFilter;", "giftCardStatusFilter", "Lcom/ovolab/asw/consumer2/network/model/order/UserGiftCard;", "getGiftCards", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lcom/ovolab/asw/consumer2/network/services/GiftCardStatusFilter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardNumber", "addGiftCard", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getFavoriteStoreList", "store", "addFavoriteStore", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "code", "removeStoreFromFavorite", "isBabyClub", "Lcom/ovolab/asw/consumer2/network/model/user/ChildrenList;", "childrenList", "updateChildren", "(Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/user/ChildrenList;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUserPatch", "(Ljava/lang/String;ZLjava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/services/UserService;", "Lz30/l;", "Lz30/a;", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class UserController {
    private final OAuthManager oAuthManager;
    private final l<Credentials, j0> onCredentials;
    private final z30.a<j0> onInvalidateToken;
    private final l<Token, j0> onTokenChanged;
    private final l<User, j0> onUserUpdated;
    private final UserService service;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$activatePersonalOffer$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$activatePersonalOffer$2", f = "UserController.kt", l = {196}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$offerId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new AnonymousClass2(this.$userId, this.$offerId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$offerId;
            this.label = 1;
            Object objActivatePersonalOffer = userService.activatePersonalOffer(str, str2, this);
            return objActivatePersonalOffer == objF ? objF : objActivatePersonalOffer;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$activatePersonalOfferReturningOffer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$activatePersonalOfferReturningOffer$2", f = "UserController.kt", l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/ActivatedOffersResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17522 extends m implements l<Continuation<? super y<ActivatedOffersResponse>>, Object> {
        final /* synthetic */ String $offerCode;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17522(String str, String str2, Continuation<? super C17522> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$offerCode = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17522(this.$userId, this.$offerCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$offerCode;
            this.label = 1;
            Object objActivatePersonalOfferReturningOffer = userService.activatePersonalOfferReturningOffer(str, str2, this);
            return objActivatePersonalOfferReturningOffer == objF ? objF : objActivatePersonalOfferReturningOffer;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ActivatedOffersResponse>> continuation) {
            return ((C17522) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$addFavoriteStore$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$addFavoriteStore$2", f = "UserController.kt", l = {412}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17532 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ StoreStock $store;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17532(String str, StoreStock storeStock, Continuation<? super C17532> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$store = storeStock;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17532(this.$userId, this.$store, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            StoreStock storeStock = this.$store;
            this.label = 1;
            Object objAddFavoriteStore = userService.addFavoriteStore(str, storeStock, this);
            return objAddFavoriteStore == objF ? objF : objAddFavoriteStore;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17532) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$addGiftCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$addGiftCard$2", f = "UserController.kt", l = {395}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17542 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $cardNumber;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17542(String str, String str2, Continuation<? super C17542> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$cardNumber = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17542(this.$userId, this.$cardNumber, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Map<String, String> mapF = r0.f(z.a("cardNumber", this.$cardNumber));
            this.label = 1;
            Object objAddGiftCard = userService.addGiftCard(str, mapF, this);
            return objAddGiftCard == objF ? objF : objAddGiftCard;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17542) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$attachLoyaltyCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$attachLoyaltyCard$2", f = "UserController.kt", l = {295}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17552 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17552(Map<String, ? extends Object> map, String str, Continuation<? super C17552> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17552(this.$fields, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objAttachLoyaltyCard = userService.attachLoyaltyCard(map, str, this);
            return objAttachLoyaltyCard == objF ? objF : objAttachLoyaltyCard;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17552) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {46}, m = "changeLoginName")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass1 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.changeLoginName((String) null, (Map<String, ? extends Object>) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$2", f = "UserController.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17562 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17562(String str, Map<String, ? extends Object> map, Continuation<? super C17562> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17562(this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objChangeLoginName = userService.changeLoginName(str, map, this);
            return objChangeLoginName == objF ? objF : objChangeLoginName;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17562) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$4, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {R.styleable.AppCompatTheme_dropdownListPreferredItemHeight}, m = "changeLoginName")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass4 extends d {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.changeLoginName((String) null, (String) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$5, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$5", f = "UserController.kt", l = {68}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass5 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $newLoginName;
        final /* synthetic */ String $password;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(String str, String str2, String str3, Continuation<? super AnonymousClass5> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$newLoginName = str2;
            this.$password = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new AnonymousClass5(this.$userId, this.$newLoginName, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$newLoginName;
            String str3 = this.$password;
            this.label = 1;
            Object objChangeLoginName = userService.changeLoginName(str, str2, str3, this);
            return objChangeLoginName == objF ? objF : objChangeLoginName;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass5) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "changePassword")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C17571 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17571(Continuation<? super C17571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.changePassword((String) null, (String) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$2", f = "UserController.kt", l = {R.styleable.AppCompatTheme_panelMenuListTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17582 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $newPassword;
        final /* synthetic */ String $oldPassword;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17582(String str, String str2, String str3, Continuation<? super C17582> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$newPassword = str2;
            this.$oldPassword = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17582(this.$userId, this.$newPassword, this.$oldPassword, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$newPassword;
            String str3 = this.$oldPassword;
            this.label = 1;
            Object objChangePassword = userService.changePassword(str, str2, str3, this);
            return objChangePassword == objF ? objF : objChangePassword;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17582) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {105}, m = "changePassword")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C17594 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17594(Continuation<? super C17594> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.changePassword((String) null, (Map<String, ? extends Object>) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$5, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$5", f = "UserController.kt", l = {106}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17605 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17605(String str, Map<String, ? extends Object> map, Continuation<? super C17605> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17605(this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objChangePassword = userService.changePassword(str, map, this);
            return objChangePassword == objF ? objF : objChangePassword;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17605) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$7, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {R.styleable.AppCompatTheme_windowNoTitle}, m = "changePassword")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class AnonymousClass7 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass7(Continuation<? super AnonymousClass7> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.changePassword(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$8, reason: invalid class name */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$8", f = "UserController.kt", l = {127}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass8 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $newPassword;
        final /* synthetic */ String $newPasswordCheck;
        final /* synthetic */ String $oldPassword;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(String str, String str2, String str3, String str4, Continuation<? super AnonymousClass8> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$newPassword = str2;
            this.$newPasswordCheck = str3;
            this.$oldPassword = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new AnonymousClass8(this.$userId, this.$newPassword, this.$newPasswordCheck, this.$oldPassword, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            ChangePasswordWsDTO changePasswordWsDTO = new ChangePasswordWsDTO(this.$newPassword, this.$newPasswordCheck, this.$oldPassword);
            this.label = 1;
            Object objChangePassword = userService.changePassword(str, changePasswordWsDTO, this);
            return objChangePassword == objF ? objF : objChangePassword;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((AnonymousClass8) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$claimPoints$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$claimPoints$2", f = "UserController.kt", l = {373}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/ClaimedPointsResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17612 extends m implements l<Continuation<? super y<ClaimedPointsResponse>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17612(String str, Map<String, ? extends Object> map, Continuation<? super C17612> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17612(this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objClaimPoints = userService.claimPoints(str, map, this);
            return objClaimPoints == objF ? objF : objClaimPoints;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ClaimedPointsResponse>> continuation) {
            return ((C17612) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$deactivateCustomerForm$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$deactivateCustomerForm$2", f = "UserController.kt", l = {320}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17622 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ DeactivateCustomerForm $deactivateCustomerForm;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17622(String str, DeactivateCustomerForm deactivateCustomerForm, Continuation<? super C17622> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$deactivateCustomerForm = deactivateCustomerForm;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17622(this.$userId, this.$deactivateCustomerForm, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            DeactivateCustomerForm deactivateCustomerForm = this.$deactivateCustomerForm;
            this.label = 1;
            Object objDeactivateUser = userService.deactivateUser(str, deactivateCustomerForm, this);
            return objDeactivateUser == objF ? objF : objDeactivateUser;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17622) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$deleteUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$deleteUser$2", f = "UserController.kt", l = {269}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17632 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17632(String str, Continuation<? super C17632> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17632(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object objDeleteUser = userService.deleteUser(str, this);
            return objDeleteUser == objF ? objF : objDeleteUser;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17632) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getAgreements$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getAgreements$2", f = "UserController.kt", l = {311}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17642 extends m implements l<Continuation<? super y<CustomerAgreements>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17642(String str, Continuation<? super C17642> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17642(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object agreements = userService.getAgreements(str, this);
            return agreements == objF ? objF : agreements;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CustomerAgreements>> continuation) {
            return ((C17642) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getDigitalSavingsAvailableOffers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getDigitalSavingsAvailableOffers$2", f = "UserController.kt", l = {213}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17652 extends m implements l<Continuation<? super y<List<? extends Promotion>>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17652(String str, Continuation<? super C17652> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17652(this.$userId, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends Promotion>>> continuation) {
            return invoke2((Continuation<? super y<List<Promotion>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object digitalSavingsAvailableOffers = userService.getDigitalSavingsAvailableOffers(str, this);
            return digitalSavingsAvailableOffers == objF ? objF : digitalSavingsAvailableOffers;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<Promotion>>> continuation) {
            return ((C17652) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getFavoriteStoreList$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getFavoriteStoreList$2", f = "UserController.kt", l = {403}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lgk0/y;", "", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17662 extends m implements l<Continuation<? super y<List<? extends StoreStock>>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17662(String str, Continuation<? super C17662> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17662(this.$userId, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super y<List<? extends StoreStock>>> continuation) {
            return invoke2((Continuation<? super y<List<StoreStock>>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object favoriteStoreList = userService.getFavoriteStoreList(str, this);
            return favoriteStoreList == objF ? objF : favoriteStoreList;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super y<List<StoreStock>>> continuation) {
            return ((C17662) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getGiftCards$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getGiftCards$2", f = "UserController.kt", l = {386}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/order/UserGiftCard;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17672 extends m implements l<Continuation<? super y<UserGiftCard>>, Object> {
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ GiftCardStatusFilter $giftCardStatusFilter;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17672(String str, FieldsRequested fieldsRequested, GiftCardStatusFilter giftCardStatusFilter, Continuation<? super C17672> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = fieldsRequested;
            this.$giftCardStatusFilter = giftCardStatusFilter;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17672(this.$userId, this.$fields, this.$giftCardStatusFilter, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            FieldsRequested fieldsRequested = this.$fields;
            GiftCardStatusFilter giftCardStatusFilter = this.$giftCardStatusFilter;
            this.label = 1;
            Object giftCards = userService.getGiftCards(str, fieldsRequested, giftCardStatusFilter, this);
            return giftCards == objF ? objF : giftCards;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<UserGiftCard>> continuation) {
            return ((C17672) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {148}, m = "getUser")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C17681 extends d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C17681(Continuation<? super C17681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.getUser(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$2", f = "UserController.kt", l = {149}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17692 extends m implements l<Continuation<? super y<User>>, Object> {
        final /* synthetic */ Boolean $updateFromCrm;
        final /* synthetic */ Boolean $updateInCrm;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17692(String str, Boolean bool, Boolean bool2, Continuation<? super C17692> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$updateInCrm = bool;
            this.$updateFromCrm = bool2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17692(this.$userId, this.$updateInCrm, this.$updateFromCrm, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Boolean bool = this.$updateInCrm;
            Boolean bool2 = this.$updateFromCrm;
            this.label = 1;
            Object user = userService.getUser(str, bool, bool2, this);
            return user == objF ? objF : user;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<User>> continuation) {
            return ((C17692) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getUserBuyBoxOffers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getUserBuyBoxOffers$2", f = "UserController.kt", l = {167}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/BuyBoxOffer;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17702 extends m implements l<Continuation<? super y<BuyBoxOffer>>, Object> {
        final /* synthetic */ String $cartId;
        final /* synthetic */ Integer $currentPage;
        final /* synthetic */ FieldsRequested $fields;
        final /* synthetic */ Integer $pageSize;
        final /* synthetic */ String $productCode;
        final /* synthetic */ String $sortOption;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17702(String str, String str2, String str3, Integer num, FieldsRequested fieldsRequested, Integer num2, String str4, Continuation<? super C17702> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$productCode = str2;
            this.$cartId = str3;
            this.$currentPage = num;
            this.$fields = fieldsRequested;
            this.$pageSize = num2;
            this.$sortOption = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17702(this.$userId, this.$productCode, this.$cartId, this.$currentPage, this.$fields, this.$pageSize, this.$sortOption, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$productCode;
            String str3 = this.$cartId;
            Integer num = this.$currentPage;
            FieldsRequested fieldsRequested = this.$fields;
            Integer num2 = this.$pageSize;
            String str4 = this.$sortOption;
            this.label = 1;
            Object userBuyBoxOffers = userService.getUserBuyBoxOffers(str, str2, str3, num, fieldsRequested, num2, str4, this);
            return userBuyBoxOffers == objF ? objF : userBuyBoxOffers;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<BuyBoxOffer>> continuation) {
            return ((C17702) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getUserOffers$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getUserOffers$2", f = "UserController.kt", l = {181}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/UserOffer;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17712 extends m implements l<Continuation<? super y<UserOffer>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17712(String str, Continuation<? super C17712> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17712(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object userOffers = userService.getUserOffers(str, this);
            return userOffers == objF ? objF : userOffers;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<UserOffer>> continuation) {
            return ((C17712) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$getVipRewards$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$getVipRewards$2", f = "UserController.kt", l = {361}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u00040\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lgk0/y;", "Ljava/util/HashMap;", "", "Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "Lkotlin/collections/HashMap;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17722 extends m implements l<Continuation<? super y<HashMap<String, VipReward>>>, Object> {
        final /* synthetic */ String $codes;
        final /* synthetic */ FieldsRequested $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17722(String str, FieldsRequested fieldsRequested, Continuation<? super C17722> continuation) {
            super(1, continuation);
            this.$codes = str;
            this.$fields = fieldsRequested;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17722(this.$codes, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$codes;
            FieldsRequested fieldsRequested = this.$fields;
            this.label = 1;
            Object vipRewards = userService.getVipRewards(str, fieldsRequested, this);
            return vipRewards == objF ? objF : vipRewards;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<HashMap<String, VipReward>>> continuation) {
            return ((C17722) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$maskUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$maskUser$2", f = "UserController.kt", l = {277}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17732 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17732(String str, Continuation<? super C17732> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17732(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object objMaskUser = userService.maskUser(str, this);
            return objMaskUser == objF ? objF : objMaskUser;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17732) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$registerUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController", f = "UserController.kt", l = {221, 228}, m = "registerUser")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C17741 extends d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17741(Continuation<? super C17741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserController.this.registerUser(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$registerUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$registerUser$2", f = "UserController.kt", l = {222}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17752 extends m implements l<Continuation<? super y<User>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17752(Map<String, ? extends Object> map, Continuation<? super C17752> continuation) {
            super(1, continuation);
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17752(this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objRegisterUser = userService.registerUser(map, this);
            return objRegisterUser == objF ? objF : objRegisterUser;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<User>> continuation) {
            return ((C17752) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$registrationOnOrderConfirm$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$registrationOnOrderConfirm$2", f = "UserController.kt", l = {338}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17762 extends m implements l<Continuation<? super y<User>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17762(String str, Map<String, ? extends Object> map, Continuation<? super C17762> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17762(this.$userId, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objRegisterOnOrderConfirm = userService.registerOnOrderConfirm(str, map, this);
            return objRegisterOnOrderConfirm == objF ? objF : objRegisterOnOrderConfirm;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<User>> continuation) {
            return ((C17762) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$removeStoreFromFavorite$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$removeStoreFromFavorite$2", f = "UserController.kt", l = {421}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17772 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17772(String str, String str2, Continuation<? super C17772> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$code = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17772(this.$userId, this.$code, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$code;
            this.label = 1;
            Object objRemoveStoreFromFavorite = userService.removeStoreFromFavorite(str, str2, this);
            return objRemoveStoreFromFavorite == objF ? objF : objRemoveStoreFromFavorite;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17772) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$requestLoyaltyCard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$requestLoyaltyCard$2", f = "UserController.kt", l = {286}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17782 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17782(Map<String, ? extends Object> map, String str, Continuation<? super C17782> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17782(this.$fields, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objRequestLoyaltyCard = userService.requestLoyaltyCard(map, str, this);
            return objRequestLoyaltyCard == objF ? objF : objRequestLoyaltyCard;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17782) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$setUserOffer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$setUserOffer$2", f = "UserController.kt", l = {187}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17792 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ String $offerId;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17792(String str, String str2, Continuation<? super C17792> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$offerId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17792(this.$userId, this.$offerId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            String str2 = this.$offerId;
            MasterBrand masterBrand = new MasterBrand(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
            this.label = 1;
            Object userOffer = userService.setUserOffer(str, str2, masterBrand, this);
            return userOffer == objF ? objF : userOffer;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17792) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updateAgreements$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updateAgreements$2", f = "UserController.kt", l = {329}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/CustomerAgreements;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17802 extends m implements l<Continuation<? super y<CustomerAgreements>>, Object> {
        final /* synthetic */ CustomerAgreements $customerAgreements;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17802(CustomerAgreements customerAgreements, String str, Continuation<? super C17802> continuation) {
            super(1, continuation);
            this.$customerAgreements = customerAgreements;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17802(this.$customerAgreements, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            CustomerAgreements customerAgreements = this.$customerAgreements;
            String str = this.$userId;
            this.label = 1;
            Object objUpdateAgreements = userService.updateAgreements(customerAgreements, str, this);
            return objUpdateAgreements == objF ? objF : objUpdateAgreements;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<CustomerAgreements>> continuation) {
            return ((C17802) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updateChildren$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updateChildren$2", f = "UserController.kt", l = {431}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/ChildrenList;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17812 extends m implements l<Continuation<? super y<ChildrenList>>, Object> {
        final /* synthetic */ ChildrenList $childrenList;
        final /* synthetic */ boolean $isBabyClub;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17812(String str, boolean z11, ChildrenList childrenList, Continuation<? super C17812> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$isBabyClub = z11;
            this.$childrenList = childrenList;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17812(this.$userId, this.$isBabyClub, this.$childrenList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            boolean z11 = this.$isBabyClub;
            ChildrenList childrenList = this.$childrenList;
            this.label = 1;
            Object objUpdateChildren = userService.updateChildren(str, z11, childrenList, this);
            return objUpdateChildren == objF ? objF : objUpdateChildren;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<ChildrenList>> continuation) {
            return ((C17812) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updatePhone$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updatePhone$2", f = "UserController.kt", l = {348}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17822 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ boolean $updateInCrm;
        final /* synthetic */ User $user;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17822(String str, boolean z11, User user, Continuation<? super C17822> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$updateInCrm = z11;
            this.$user = user;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17822(this.$userId, this.$updateInCrm, this.$user, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            boolean z11 = this.$updateInCrm;
            User user = this.$user;
            this.label = 1;
            Object objUpdatePhone = userService.updatePhone(str, z11, user, this);
            return objUpdatePhone == objF ? objF : objUpdatePhone;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17822) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updateUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updateUser$2", f = "UserController.kt", l = {246}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17832 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17832(Map<String, ? extends Object> map, String str, Continuation<? super C17832> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17832(this.$fields, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objUpdateUser = userService.updateUser(map, str, this);
            return objUpdateUser == objF ? objF : objUpdateUser;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17832) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updateUserPatch$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updateUserPatch$2", f = "UserController.kt", l = {445}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17842 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ boolean $isBabyClub;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17842(String str, boolean z11, Map<String, Object> map, Continuation<? super C17842> continuation) {
            super(1, continuation);
            this.$userId = str;
            this.$isBabyClub = z11;
            this.$fields = map;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17842(this.$userId, this.$isBabyClub, this.$fields, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            boolean z11 = this.$isBabyClub;
            Map<String, Object> map = this.$fields;
            this.label = 1;
            Object objUpdateUserPatch = userService.updateUserPatch(str, z11, map, this);
            return objUpdateUserPatch == objF ? objF : objUpdateUserPatch;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17842) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$updateUserPut$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$updateUserPut$2", f = "UserController.kt", l = {261}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Ll30/j0;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17852 extends m implements l<Continuation<? super y<j0>>, Object> {
        final /* synthetic */ Map<String, Object> $fields;
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17852(Map<String, ? extends Object> map, String str, Continuation<? super C17852> continuation) {
            super(1, continuation);
            this.$fields = map;
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17852(this.$fields, this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            Map<String, Object> map = this.$fields;
            String str = this.$userId;
            this.label = 1;
            Object objUpdateUserPut = userService.updateUserPut(map, str, this);
            return objUpdateUserPut == objF ? objF : objUpdateUserPut;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<j0>> continuation) {
            return ((C17852) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.network.network.controller.UserController$verifyDateOfBirth$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserController.kt */
    @f(c = "com.ovolab.asw.consumer2.network.network.controller.UserController$verifyDateOfBirth$2", f = "UserController.kt", l = {252}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationResponse;", "<anonymous>", "()Lgk0/y;"}, k = 3, mv = {2, 1, 0})
    static final class C17862 extends m implements l<Continuation<? super y<AgeVerificationResponse>>, Object> {
        final /* synthetic */ String $userId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17862(String str, Continuation<? super C17862> continuation) {
            super(1, continuation);
            this.$userId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Continuation<?> continuation) {
            return UserController.this.new C17862(this.$userId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.label;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            UserService userService = UserController.this.service;
            String str = this.$userId;
            this.label = 1;
            Object objVerifyDateOfBirth = userService.verifyDateOfBirth(str, this);
            return objVerifyDateOfBirth == objF ? objF : objVerifyDateOfBirth;
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super y<AgeVerificationResponse>> continuation) {
            return ((C17862) create(continuation)).invokeSuspend(j0.f45804a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserController(UserService service, l<? super Credentials, j0> lVar, l<? super User, j0> lVar2, l<? super Token, j0> lVar3, z30.a<j0> onInvalidateToken, OAuthManager oAuthManager) {
        s.i(service, "service");
        s.i(onInvalidateToken, "onInvalidateToken");
        s.i(oAuthManager, "oAuthManager");
        this.service = service;
        this.onCredentials = lVar;
        this.onUserUpdated = lVar2;
        this.onTokenChanged = lVar3;
        this.onInvalidateToken = onInvalidateToken;
        this.oAuthManager = oAuthManager;
    }

    public static /* synthetic */ Object activatePersonalOffer$default(UserController userController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.activatePersonalOffer(str, str2, continuation);
    }

    public static /* synthetic */ Object activatePersonalOfferReturningOffer$default(UserController userController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.activatePersonalOfferReturningOffer(str, str2, continuation);
    }

    public static /* synthetic */ Object addFavoriteStore$default(UserController userController, String str, StoreStock storeStock, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.addFavoriteStore(str, storeStock, continuation);
    }

    public static /* synthetic */ Object addGiftCard$default(UserController userController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.addGiftCard(str, str2, continuation);
    }

    public static /* synthetic */ Object attachLoyaltyCard$default(UserController userController, Map map, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        return userController.attachLoyaltyCard(map, str, continuation);
    }

    public static /* synthetic */ Object changeLoginName$default(UserController userController, String str, Map map, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return userController.changeLoginName(str, (Map<String, ? extends Object>) map, str2, (Continuation<? super ResponseApi<j0, y<j0>>>) continuation);
    }

    public static /* synthetic */ Object changePassword$default(UserController userController, String str, String str2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.changePassword(str, str2, str3, (Continuation<? super ResponseApi<j0, y<j0>>>) continuation);
    }

    public static /* synthetic */ Object claimPoints$default(UserController userController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.claimPoints(str, map, continuation);
    }

    public static /* synthetic */ Object deactivateCustomerForm$default(UserController userController, String str, DeactivateCustomerForm deactivateCustomerForm, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            deactivateCustomerForm = new DeactivateCustomerForm(null, 1, null);
        }
        return userController.deactivateCustomerForm(str, deactivateCustomerForm, continuation);
    }

    public static /* synthetic */ Object deleteUser$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.deleteUser(str, continuation);
    }

    public static /* synthetic */ Object getAgreements$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.getAgreements(str, continuation);
    }

    public static /* synthetic */ Object getDigitalSavingsAvailableOffers$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.getDigitalSavingsAvailableOffers(str, continuation);
    }

    public static /* synthetic */ Object getFavoriteStoreList$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.getFavoriteStoreList(str, continuation);
    }

    public static /* synthetic */ Object getGiftCards$default(UserController userController, String str, FieldsRequested fieldsRequested, GiftCardStatusFilter giftCardStatusFilter, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.PAYMENT;
        }
        if ((i11 & 4) != 0) {
            giftCardStatusFilter = GiftCardStatusFilter.ACTIVE;
        }
        return userController.getGiftCards(str, fieldsRequested, giftCardStatusFilter, continuation);
    }

    public static /* synthetic */ Object getUser$default(UserController userController, String str, Boolean bool, Boolean bool2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        if ((i11 & 4) != 0) {
            bool2 = null;
        }
        return userController.getUser(str, bool, bool2, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getUserBuyBoxOffers$default(UserController userController, String str, String str2, String str3, Integer num, FieldsRequested fieldsRequested, Integer num2, String str4, Continuation continuation, int i11, Object obj) {
        String str5;
        Continuation continuation2;
        FieldsRequested fieldsRequested2;
        Integer num3;
        String str6;
        Integer num4;
        String str7;
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        if ((i11 & 8) != 0) {
            num = null;
        }
        if ((i11 & 16) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        if ((i11 & 32) != 0) {
            num2 = null;
        }
        if ((i11 & 64) != 0) {
            str5 = null;
            fieldsRequested2 = fieldsRequested;
            continuation2 = continuation;
            str6 = str3;
            num3 = num2;
            str7 = str;
            num4 = num;
        } else {
            str5 = str4;
            continuation2 = continuation;
            fieldsRequested2 = fieldsRequested;
            num3 = num2;
            str6 = str3;
            num4 = num;
            str7 = str;
        }
        return userController.getUserBuyBoxOffers(str7, str2, str6, num4, fieldsRequested2, num3, str5, continuation2);
    }

    public static /* synthetic */ Object getUserOffers$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.getUserOffers(str, continuation);
    }

    public static /* synthetic */ Object getVipRewards$default(UserController userController, String str, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            fieldsRequested = FieldsRequested.DEFAULT;
        }
        return userController.getVipRewards(str, fieldsRequested, continuation);
    }

    public static /* synthetic */ Object maskUser$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.maskUser(str, continuation);
    }

    public static /* synthetic */ Object registerUser$default(UserController userController, Map map, Credentials credentials, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            credentials = null;
        }
        return userController.registerUser(map, credentials, continuation);
    }

    public static /* synthetic */ Object registrationOnOrderConfirm$default(UserController userController, String str, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = User.ANONYMOUS_USER;
        }
        return userController.registrationOnOrderConfirm(str, map, continuation);
    }

    public static /* synthetic */ Object removeStoreFromFavorite$default(UserController userController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.removeStoreFromFavorite(str, str2, continuation);
    }

    public static /* synthetic */ Object requestLoyaltyCard$default(UserController userController, Map map, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        return userController.requestLoyaltyCard(map, str, continuation);
    }

    public static /* synthetic */ Object setUserOffer$default(UserController userController, String str, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.setUserOffer(str, str2, continuation);
    }

    public static /* synthetic */ Object updateAgreements$default(UserController userController, String str, CustomerAgreements customerAgreements, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.updateAgreements(str, customerAgreements, continuation);
    }

    public static /* synthetic */ Object updateChildren$default(UserController userController, String str, boolean z11, ChildrenList childrenList, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.updateChildren(str, z11, childrenList, continuation);
    }

    public static /* synthetic */ Object updatePhone$default(UserController userController, String str, boolean z11, User user, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.updatePhone(str, z11, user, continuation);
    }

    public static /* synthetic */ Object updateUser$default(UserController userController, Map map, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        return userController.updateUser(map, str, continuation);
    }

    public static /* synthetic */ Object updateUserPatch$default(UserController userController, String str, boolean z11, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.updateUserPatch(str, z11, map, continuation);
    }

    public static /* synthetic */ Object updateUserPut$default(UserController userController, Map map, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "current";
        }
        return userController.updateUserPut(map, str, continuation);
    }

    public static /* synthetic */ Object verifyDateOfBirth$default(UserController userController, String str, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.verifyDateOfBirth(str, continuation);
    }

    public final Object activatePersonalOffer(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new AnonymousClass2(str, str2, null), continuation);
    }

    public final Object activatePersonalOfferReturningOffer(String str, String str2, Continuation<? super ResponseApi<? extends ActivatedOffersResponse, ? extends y<? extends ActivatedOffersResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17522(str, str2, null), continuation);
    }

    public final Object addFavoriteStore(String str, StoreStock storeStock, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17532(str, storeStock, null), continuation);
    }

    public final Object addGiftCard(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17542(str, str2, null), continuation);
    }

    public final Object attachLoyaltyCard(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17552(map, str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changeLoginName(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r9) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$1
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r6 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r6
            l30.v.b(r9)
            goto L51
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            l30.v.b(r9)
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$2 r9 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$2
            r9.<init>(r6, r7, r3)
            r0.L$0 = r5
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r9, r0)
            if (r9 != r1) goto L50
            return r1
        L50:
            r6 = r5
        L51:
            r7 = r9
            com.ovolab.asw.consumer2.network.network.ResponseApi r7 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r7
            boolean r7 = r7.isSuccessful()
            if (r7 == 0) goto L74
            z30.a<l30.j0> r7 = r6.onInvalidateToken
            r7.invoke()
            if (r8 == 0) goto L74
            boolean r7 = x60.r.q0(r8)
            if (r7 == 0) goto L68
            goto L74
        L68:
            z30.l<com.ovolab.asw.consumer2.utils.Credentials, l30.j0> r6 = r6.onCredentials
            if (r6 == 0) goto L74
            com.ovolab.asw.consumer2.utils.Credentials r7 = new com.ovolab.asw.consumer2.utils.Credentials
            r7.<init>(r3, r8)
            r6.invoke(r7)
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.changeLoginName(java.lang.String, java.util.Map, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changePassword(java.lang.String r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r14) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.C17571
            if (r0 == 0) goto L13
            r0 = r14
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.UserController.C17571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r11 = r0.L$1
            r12 = r11
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r11 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r11
            l30.v.b(r14)
            r5 = r10
            goto L57
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            l30.v.b(r14)
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$2 r4 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r14 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r4, r0)
            if (r14 != r1) goto L55
            return r1
        L55:
            r11 = r5
            r12 = r7
        L57:
            r13 = r14
            com.ovolab.asw.consumer2.network.network.ResponseApi r13 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r13
            boolean r13 = r13.isSuccessful()
            if (r13 == 0) goto L72
            z30.a<l30.j0> r13 = r11.onInvalidateToken
            r13.invoke()
            z30.l<com.ovolab.asw.consumer2.utils.Credentials, l30.j0> r11 = r11.onCredentials
            if (r11 == 0) goto L72
            com.ovolab.asw.consumer2.utils.Credentials r13 = new com.ovolab.asw.consumer2.utils.Credentials
            r0 = 0
            r13.<init>(r0, r12)
            r11.invoke(r13)
        L72:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.changePassword(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object claimPoints(String str, Map<String, ? extends Object> map, Continuation<? super ResponseApi<? extends ClaimedPointsResponse, ? extends y<? extends ClaimedPointsResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17612(str, map, null), continuation);
    }

    public final Object deactivateCustomerForm(String str, DeactivateCustomerForm deactivateCustomerForm, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17622(str, deactivateCustomerForm, null), continuation);
    }

    public final Object deleteUser(String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17632(str, null), continuation);
    }

    public final Object getAgreements(String str, Continuation<? super ResponseApi<CustomerAgreements, y<CustomerAgreements>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17642(str, null), continuation);
    }

    public final Object getDigitalSavingsAvailableOffers(String str, Continuation<? super ResponseApi<? extends List<Promotion>, ? extends y<? extends List<Promotion>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17652(str, null), continuation);
    }

    public final Object getFavoriteStoreList(String str, Continuation<? super ResponseApi<? extends List<StoreStock>, ? extends y<? extends List<StoreStock>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17662(str, null), continuation);
    }

    public final Object getGiftCards(String str, FieldsRequested fieldsRequested, GiftCardStatusFilter giftCardStatusFilter, Continuation<? super ResponseApi<? extends UserGiftCard, ? extends y<? extends UserGiftCard>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17672(str, fieldsRequested, giftCardStatusFilter, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUser(java.lang.String r11, java.lang.Boolean r12, java.lang.Boolean r13, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<com.ovolab.asw.consumer2.network.model.user.User, gk0.y<com.ovolab.asw.consumer2.network.model.user.User>>> r14) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.C17681
            if (r0 == 0) goto L13
            r0 = r14
            com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$1 r0 = (com.ovolab.asw.consumer2.network.network.controller.UserController.C17681) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$1 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.L$1
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r12 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r12 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r12
            l30.v.b(r14)
            r5 = r10
            goto L56
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            l30.v.b(r14)
            com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$2 r4 = new com.ovolab.asw.consumer2.network.network.controller.UserController$getUser$2
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r14 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r4, r0)
            if (r14 != r1) goto L54
            return r1
        L54:
            r12 = r5
            r11 = r6
        L56:
            r13 = r14
            com.ovolab.asw.consumer2.network.network.ResponseApi r13 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r13
            java.lang.String r0 = "current"
            boolean r11 = kotlin.jvm.internal.s.e(r11, r0)
            if (r11 == 0) goto L7c
            boolean r11 = r13.isSuccessful()
            if (r11 == 0) goto L7c
            z30.l<com.ovolab.asw.consumer2.network.model.user.User, l30.j0> r11 = r12.onUserUpdated
            if (r11 == 0) goto L7c
            gk0.y r12 = r13.getResponse()
            if (r12 == 0) goto L78
            java.lang.Object r12 = r12.a()
            com.ovolab.asw.consumer2.network.model.user.User r12 = (com.ovolab.asw.consumer2.network.model.user.User) r12
            goto L79
        L78:
            r12 = 0
        L79:
            r11.invoke(r12)
        L7c:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.getUser(java.lang.String, java.lang.Boolean, java.lang.Boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object getUserBuyBoxOffers(String str, String str2, String str3, Integer num, FieldsRequested fieldsRequested, Integer num2, String str4, Continuation<? super ResponseApi<? extends BuyBoxOffer, ? extends y<? extends BuyBoxOffer>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17702(str, str2, str3, num, fieldsRequested, num2, str4, null), continuation);
    }

    public final Object getUserOffers(String str, Continuation<? super ResponseApi<? extends UserOffer, ? extends y<? extends UserOffer>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17712(str, null), continuation);
    }

    public final Object getVipRewards(String str, FieldsRequested fieldsRequested, Continuation<? super ResponseApi<? extends HashMap<String, VipReward>, ? extends y<? extends HashMap<String, VipReward>>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17722(str, fieldsRequested, null), continuation);
    }

    public final void logout(Context context) {
        s.i(context, "context");
        StorageManager storageManager = StorageManager.INSTANCE;
        storageManager.removeToken(context);
        storageManager.removeGuestToken(context);
        storageManager.removeCredentials(context);
        storageManager.removeSocialCredentials(context);
        l<User, j0> lVar = this.onUserUpdated;
        if (lVar != null) {
            lVar.invoke(null);
        }
        l<Token, j0> lVar2 = this.onTokenChanged;
        if (lVar2 != null) {
            lVar2.invoke(null);
        }
    }

    public final Object maskUser(String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17732(str, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object registerUser(java.util.Map<java.lang.String, ? extends java.lang.Object> r11, com.ovolab.asw.consumer2.utils.Credentials r12, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<com.ovolab.asw.consumer2.network.model.user.User, gk0.y<com.ovolab.asw.consumer2.network.model.user.User>>> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.registerUser(java.util.Map, com.ovolab.asw.consumer2.utils.Credentials, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object registrationOnOrderConfirm(String str, Map<String, ? extends Object> map, Continuation<? super ResponseApi<User, y<User>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17762(str, map, null), continuation);
    }

    public final Object removeStoreFromFavorite(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17772(str, str2, null), continuation);
    }

    public final Object requestLoyaltyCard(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17782(map, str, null), continuation);
    }

    public final Object setUserOffer(String str, String str2, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17792(str, str2, null), continuation);
    }

    public final Object updateAgreements(String str, CustomerAgreements customerAgreements, Continuation<? super ResponseApi<CustomerAgreements, y<CustomerAgreements>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17802(customerAgreements, str, null), continuation);
    }

    public final Object updateChildren(String str, boolean z11, ChildrenList childrenList, Continuation<? super ResponseApi<? extends ChildrenList, ? extends y<? extends ChildrenList>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17812(str, z11, childrenList, null), continuation);
    }

    public final Object updatePhone(String str, boolean z11, User user, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17822(str, z11, user, null), continuation);
    }

    public final Object updateUser(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17832(map, str, null), continuation);
    }

    public final Object updateUserPatch(String str, boolean z11, Map<String, Object> map, Continuation<? super ResponseApi<? extends j0, ? extends y<? extends j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17842(str, z11, map, null), continuation);
    }

    public final Object updateUserPut(Map<String, ? extends Object> map, String str, Continuation<? super ResponseApi<j0, y<j0>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17852(map, str, null), continuation);
    }

    public final Object verifyDateOfBirth(String str, Continuation<? super ResponseApi<AgeVerificationResponse, y<AgeVerificationResponse>>> continuation) {
        return NetworkCallsKt.callNetwork(new C17862(str, null), continuation);
    }

    public static /* synthetic */ Object changeLoginName$default(UserController userController, String str, String str2, String str3, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.changeLoginName(str, str2, str3, (Continuation<? super ResponseApi<j0, y<j0>>>) continuation);
    }

    public static /* synthetic */ Object changePassword$default(UserController userController, String str, Map map, String str2, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        return userController.changePassword(str, (Map<String, ? extends Object>) map, str2, (Continuation<? super ResponseApi<j0, y<j0>>>) continuation);
    }

    public static /* synthetic */ Object changePassword$default(UserController userController, String str, String str2, String str3, String str4, Continuation continuation, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = "current";
        }
        return userController.changePassword(str, str2, str3, str4, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changePassword(java.lang.String r6, java.util.Map<java.lang.String, ? extends java.lang.Object> r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r9) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.C17594
            if (r0 == 0) goto L13
            r0 = r9
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$4 r0 = (com.ovolab.asw.consumer2.network.network.controller.UserController.C17594) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$4 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$4
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            java.lang.Object r6 = r0.L$1
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r6 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r6
            l30.v.b(r9)
            goto L51
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            l30.v.b(r9)
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$5 r9 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$5
            r9.<init>(r6, r7, r3)
            r0.L$0 = r5
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r9, r0)
            if (r9 != r1) goto L50
            return r1
        L50:
            r6 = r5
        L51:
            r7 = r9
            com.ovolab.asw.consumer2.network.network.ResponseApi r7 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r7
            boolean r7 = r7.isSuccessful()
            if (r7 == 0) goto L74
            z30.a<l30.j0> r7 = r6.onInvalidateToken
            r7.invoke()
            if (r8 == 0) goto L74
            boolean r7 = x60.r.q0(r8)
            if (r7 == 0) goto L68
            goto L74
        L68:
            z30.l<com.ovolab.asw.consumer2.utils.Credentials, l30.j0> r6 = r6.onCredentials
            if (r6 == 0) goto L74
            com.ovolab.asw.consumer2.utils.Credentials r7 = new com.ovolab.asw.consumer2.utils.Credentials
            r7.<init>(r8, r3)
            r6.invoke(r7)
        L74:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.changePassword(java.lang.String, java.util.Map, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserController(UserService userService, l lVar, l lVar2, l lVar3, z30.a aVar, OAuthManager oAuthManager, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        OAuthManager oAuthManager2;
        z30.a aVar2;
        l lVar4;
        lVar = (i11 & 2) != 0 ? null : lVar;
        lVar2 = (i11 & 4) != 0 ? null : lVar2;
        if ((i11 & 8) != 0) {
            oAuthManager2 = oAuthManager;
            aVar2 = aVar;
            lVar4 = null;
        } else {
            oAuthManager2 = oAuthManager;
            aVar2 = aVar;
            lVar4 = lVar3;
        }
        this(userService, lVar, lVar2, lVar4, aVar2, oAuthManager2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @l30.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changeLoginName(java.lang.String r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r14) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass4
            if (r0 == 0) goto L13
            r0 = r14
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$4 r0 = (com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$4 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$4
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r11 = r0.L$2
            r13 = r11
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r11 = r0.L$1
            r12 = r11
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r11 = r0.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r11 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r11
            l30.v.b(r14)
            r5 = r10
            goto L5f
        L38:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L40:
            l30.v.b(r14)
            com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$5 r4 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changeLoginName$5
            r9 = 0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.L$0 = r5
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r14 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r4, r0)
            if (r14 != r1) goto L5c
            return r1
        L5c:
            r11 = r5
            r12 = r7
            r13 = r8
        L5f:
            r0 = r14
            com.ovolab.asw.consumer2.network.network.ResponseApi r0 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r0
            boolean r0 = r0.isSuccessful()
            if (r0 == 0) goto L79
            z30.a<l30.j0> r0 = r11.onInvalidateToken
            r0.invoke()
            z30.l<com.ovolab.asw.consumer2.utils.Credentials, l30.j0> r11 = r11.onCredentials
            if (r11 == 0) goto L79
            com.ovolab.asw.consumer2.utils.Credentials r0 = new com.ovolab.asw.consumer2.utils.Credentials
            r0.<init>(r12, r13)
            r11.invoke(r0)
        L79:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.changeLoginName(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object changePassword(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<l30.j0, gk0.y<l30.j0>>> r15) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r2 = r15 instanceof com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass7
            if (r2 == 0) goto L14
            r2 = r15
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$7 r2 = (com.ovolab.asw.consumer2.network.network.controller.UserController.AnonymousClass7) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L14
            int r3 = r3 - r4
            r2.label = r3
        L12:
            r7 = r2
            goto L1a
        L14:
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$7 r2 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$7
            r2.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r0 = r7.result
            java.lang.Object r8 = q30.b.f()
            int r2 = r7.label
            r9 = 1
            if (r2 == 0) goto L3b
            if (r2 != r9) goto L33
            java.lang.Object r2 = r7.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r7.L$0
            com.ovolab.asw.consumer2.network.network.controller.UserController r3 = (com.ovolab.asw.consumer2.network.network.controller.UserController) r3
            l30.v.b(r0)
            goto L58
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3b:
            l30.v.b(r0)
            com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$8 r0 = new com.ovolab.asw.consumer2.network.network.controller.UserController$changePassword$8
            r6 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r0.<init>(r2, r3, r4, r5, r6)
            r7.L$0 = r10
            r7.L$1 = r12
            r7.label = r9
            java.lang.Object r0 = com.ovolab.asw.consumer2.network.network.calls.NetworkCallsKt.callNetwork(r0, r7)
            if (r0 != r8) goto L56
            return r8
        L56:
            r3 = r10
            r2 = r12
        L58:
            r4 = r0
            com.ovolab.asw.consumer2.network.network.ResponseApi r4 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r4
            boolean r4 = r4.isSuccessful()
            if (r4 == 0) goto L73
            z30.a<l30.j0> r4 = r3.onInvalidateToken
            r4.invoke()
            z30.l<com.ovolab.asw.consumer2.utils.Credentials, l30.j0> r3 = r3.onCredentials
            if (r3 == 0) goto L73
            com.ovolab.asw.consumer2.utils.Credentials r4 = new com.ovolab.asw.consumer2.utils.Credentials
            r5 = 0
            r4.<init>(r5, r2)
            r3.invoke(r4)
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.network.network.controller.UserController.changePassword(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
