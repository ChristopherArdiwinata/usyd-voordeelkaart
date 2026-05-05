package com.ovolab.asw.consumer2.app;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LinkedTreeMap;
import com.ovolab.asw.consumer2.ConfigKey;
import com.ovolab.asw.consumer2.FormManager;
import com.ovolab.asw.consumer2.UserRepository;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.app.versioning.VersionChecker;
import com.ovolab.asw.consumer2.lang.LocaleAppExtKt;
import com.ovolab.asw.consumer2.lang.locale.LocaleHelper;
import com.ovolab.asw.consumer2.lang.locale.SupportedEnvironment;
import com.ovolab.asw.consumer2.network.model.oauth.Token;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ApiManager;
import com.ovolab.asw.consumer2.network.network.ApiManagerType;
import com.ovolab.asw.consumer2.network.network.OAuthManager;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.utils.AppCheckUtilsKt;
import com.ovolab.asw.consumer2.utils.Credentials;
import com.ovolab.asw.consumer2.utils.ListenerHandler;
import com.ovolab.asw.consumer2.utils.SocialCredentials;
import com.ovolab.asw.consumer2.utils.StorageManager;
import f70.b2;
import f70.e1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import m00.a;

/* JADX INFO: compiled from: Consumer.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\b&\u0018\u0000 å\u00012\u00020\u0001:\u0002å\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0017\"\u000e\b\u0001\u0010!*\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\"\u001a\u00028\u0001¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0011¢\u0006\u0004\b%\u0010\u0013J\u0015\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b*\u0010)J\r\u0010+\u001a\u00020\t¢\u0006\u0004\b+\u0010\u000bJ%\u0010.\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\"\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b0\u0010\u001cJ\u001f\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020,H\u0004¢\u0006\u0004\b1\u00102J\u001f\u00101\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0004¢\u0006\u0004\b1\u0010\u001aJ%\u00104\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0014¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00107\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\u000bJ\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u000bJ#\u0010<\u001a\u00020\t2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001092\b\b\u0002\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0011¢\u0006\u0004\bB\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR*\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0I8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001a\u0010Q\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010\u0013R\u001b\u0010Y\u001a\u00020T8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u001b\u0010\\\u001a\u00020T8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010V\u001a\u0004\b[\u0010XR\u001b\u0010a\u001a\u00020]8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b^\u0010V\u001a\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020]8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010V\u001a\u0004\bc\u0010`R\"\u0010f\u001a\u00020e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010m\u001a\u00020l8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\u001a\u0010s\u001a\u00020\u00148\u0016X\u0096D¢\u0006\f\n\u0004\bs\u0010t\u001a\u0004\bu\u0010\u0016R\u001b\u0010z\u001a\u00020v8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bw\u0010V\u001a\u0004\bx\u0010yR;\u0010\u007f\u001a \u0012\u0004\u0012\u00020|\u0012\u0006\u0012\u0004\u0018\u00010}\u0012\u0006\u0012\u0004\u0018\u00010~\u0012\u0004\u0012\u00020\t\u0018\u00010{8\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001RU\u0010\u0085\u0001\u001a8\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0018\u0012\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0084\u00010\u0083\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010{8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0080\u0001\u001a\u0006\b\u0086\u0001\u0010\u0082\u0001RU\u0010\u0087\u0001\u001a8\b\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0018\u0012\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0084\u00010\u0083\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010{8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0080\u0001\u001a\u0006\b\u0088\u0001\u0010\u0082\u0001RD\u0010\u008c\u0001\u001a'\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\r\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0\u008b\u0001\u0018\u00010\u008a\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001RD\u0010\u0090\u0001\u001a'\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\r\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\r0\u008b\u0001\u0018\u00010\u008a\u0001\u0012\u0004\u0012\u00020\t\u0018\u00010\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u008d\u0001\u001a\u0006\b\u0091\u0001\u0010\u008f\u0001R'\u0010\u0092\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0092\u0001\u0010t\u001a\u0005\b\u0093\u0001\u0010\u0016\"\u0006\b\u0094\u0001\u0010\u0095\u0001R'\u0010\u0096\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0096\u0001\u0010R\u001a\u0005\b\u0097\u0001\u0010\u0013\"\u0006\b\u0098\u0001\u0010\u0099\u0001R5\u0010\u009b\u0001\u001a\u0004\u0018\u00010>2\t\u0010\u009a\u0001\u001a\u0004\u0018\u00010>8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0005\b\u009f\u0001\u0010AR,\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R,\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R\u0018\u0010¯\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R.\u0010±\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b±\u0001\u0010\u008d\u0001\u001a\u0006\b²\u0001\u0010\u008f\u0001R.\u0010³\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\t0\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b³\u0001\u0010\u008d\u0001\u001a\u0006\b´\u0001\u0010\u008f\u0001R&\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u00020\t0µ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R&\u0010º\u0001\u001a\t\u0012\u0004\u0012\u00020\t0µ\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bº\u0001\u0010·\u0001\u001a\u0006\b»\u0001\u0010¹\u0001R/\u0010½\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010¼\u0001\u0012\u0004\u0012\u00020\t0\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010\u008d\u0001\u001a\u0006\b¾\u0001\u0010\u008f\u0001R/\u0010À\u0001\u001a\u0012\u0012\u0007\u0012\u0005\u0018\u00010¿\u0001\u0012\u0004\u0012\u00020\t0\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÀ\u0001\u0010\u008d\u0001\u001a\u0006\bÁ\u0001\u0010\u008f\u0001R.\u0010Â\u0001\u001a\u0011\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020\t0\u0089\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÂ\u0001\u0010\u008d\u0001\u001a\u0006\bÃ\u0001\u0010\u008f\u0001R\u001b\u0010-\u001a\u00020\u00118\u0016X\u0096D¢\u0006\r\n\u0004\b-\u0010R\u001a\u0005\bÄ\u0001\u0010\u0013R\u001d\u0010Å\u0001\u001a\u00020\u00118\u0014X\u0094D¢\u0006\u000e\n\u0005\bÅ\u0001\u0010R\u001a\u0005\bÆ\u0001\u0010\u0013R)\u0010É\u0001\u001a\f\u0012\u0005\u0012\u00030È\u0001\u0018\u00010Ç\u00018\u0014X\u0094\u0004¢\u0006\u0010\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001R'\u0010Î\u0001\u001a\n\u0012\u0005\u0012\u00030Í\u00010Ç\u00018\u0014X\u0094\u0004¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ê\u0001\u001a\u0006\bÏ\u0001\u0010Ì\u0001R&\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020&0Ð\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0016\u0010Ù\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bØ\u0001\u0010\u0016R\u0018\u0010Ü\u0001\u001a\u00030Õ\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0016\u0010Þ\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bÝ\u0001\u0010\u0016R\u0016\u0010à\u0001\u001a\u00020\u00118&X¦\u0004¢\u0006\u0007\u001a\u0005\bß\u0001\u0010\u0013R\u0016\u0010â\u0001\u001a\u00020\u00148&X¦\u0004¢\u0006\u0007\u001a\u0005\bá\u0001\u0010\u0016R\u001e\u0010ä\u0001\u001a\t\u0012\u0004\u0012\u00020>0Ç\u00018&X¦\u0004¢\u0006\b\u001a\u0006\bã\u0001\u0010Ì\u0001¨\u0006æ\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/app/Consumer;", "", "Landroid/app/Application;", "context", "<init>", "(Landroid/app/Application;)V", "Lf70/b2;", "collectUserChanges", "()Lf70/b2;", "Ll30/j0;", "updateServicesConfig", "()V", "finalizeServiceCreation", "Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "token", "saveTokenExpirationDate", "(Lcom/ovolab/asw/consumer2/network/model/oauth/Token;)Lcom/ovolab/asw/consumer2/network/model/oauth/Token;", "", "getSandbox", "()Z", "", "getConfigPrefixKey", "()Ljava/lang/String;", "T", "key", "getConfigurationValue", "(Ljava/lang/String;)Ljava/lang/Object;", "getConfigurationString", "(Ljava/lang/String;)Ljava/lang/String;", "treeName", "getConfigurationStringFromTree", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "E", "configKey", "getConfigValue", "(Ljava/lang/Enum;)Ljava/lang/Object;", "areServicesInitialized", "Lcom/ovolab/asw/consumer2/app/ConsumerAppEvents;", "listener", "registerListener", "(Lcom/ovolab/asw/consumer2/app/ConsumerAppEvents;)V", "unRegisterListener", "onCreate", "Lcom/ovolab/asw/consumer2/ConfigKey;", "useLang", "requireConfigValue", "(Lcom/ovolab/asw/consumer2/ConfigKey;Z)Ljava/lang/Object;", "getLangConfigurationString", "getLangConfigurationValue", "(Lcom/ovolab/asw/consumer2/ConfigKey;)Ljava/lang/Object;", "node", "getGenericConfigurationValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "onConfigurationReadable", "onConfigurationLoadCompleted", "onVersionConfigurationLoadCompleted", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;", "events", "refresh", "checkVersion", "(Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker$Events;Z)V", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "supportedEnvironment", "onEnvironmentChanged", "(Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;)V", "isConfigurationReady", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Lf70/o0;", "scope", "Lf70/o0;", "Landroidx/lifecycle/k0;", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Landroidx/lifecycle/k0;", "getUser", "()Landroidx/lifecycle/k0;", "setUser", "(Landroidx/lifecycle/k0;)V", "loggingEnabled", "Z", "getLoggingEnabled", "Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oauthManager$delegate", "Ll30/m;", "getOauthManager", "()Lcom/ovolab/asw/consumer2/network/network/OAuthManager;", "oauthManager", "guestOauthManager$delegate", "getGuestOauthManager", "guestOauthManager", "Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiServices$delegate", "getApiServices", "()Lcom/ovolab/asw/consumer2/network/network/ApiManager;", "apiServices", "guestApiServices$delegate", "getGuestApiServices", "guestApiServices", "Ljava/util/Locale;", "deviceDefaultLocale", "Ljava/util/Locale;", "getDeviceDefaultLocale", "()Ljava/util/Locale;", "setDeviceDefaultLocale", "(Ljava/util/Locale;)V", "Lcom/ovolab/asw/consumer2/FormManager;", "formManager", "Lcom/ovolab/asw/consumer2/FormManager;", "getFormManager", "()Lcom/ovolab/asw/consumer2/FormManager;", "setFormManager", "(Lcom/ovolab/asw/consumer2/FormManager;)V", "localConfigPath", "Ljava/lang/String;", "getLocalConfigPath", "Lm00/a;", "configuration$delegate", "getConfiguration", "()Lm00/a;", "configuration", "Lkotlin/Function3;", "Lve0/b0;", "Lve0/d0;", "", "onApiCallError", "Lz30/q;", "getOnApiCallError", "()Lz30/q;", "Lkotlin/coroutines/Continuation;", "", "requestOAuthAppHeaders", "getRequestOAuthAppHeaders", "requestApiAppHeaders", "getRequestApiAppHeaders", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "onLoginWithCredentials", "Lz30/l;", "getOnLoginWithCredentials", "()Lz30/l;", "onLoginWithSocialCredentials", "getOnLoginWithSocialCredentials", "formsFolder", "getFormsFolder", "setFormsFolder", "(Ljava/lang/String;)V", "servicesCreated", "getServicesCreated", "setServicesCreated", "(Z)V", "value", "currentEnvironment", "Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "getCurrentEnvironment", "()Lcom/ovolab/asw/consumer2/lang/locale/SupportedEnvironment;", "setCurrentEnvironment", "Landroid/content/Context;", "contextLang", "Landroid/content/Context;", "getContextLang", "()Landroid/content/Context;", "setContextLang", "(Landroid/content/Context;)V", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "versionChecker", "Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "getVersionChecker", "()Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;", "setVersionChecker", "(Lcom/ovolab/asw/consumer2/app/versioning/VersionChecker;)V", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "onTokenChanged", "getOnTokenChanged", "onGuestTokenChanged", "getOnGuestTokenChanged", "Lkotlin/Function0;", "onInvalidateToken", "Lz30/a;", "getOnInvalidateToken", "()Lz30/a;", "onInvalidateGuestToken", "getOnInvalidateGuestToken", "Lcom/ovolab/asw/consumer2/utils/Credentials;", "onCredentials", "getOnCredentials", "Lcom/ovolab/asw/consumer2/utils/SocialCredentials;", "onSocialCredentials", "getOnSocialCredentials", "onUserUpdated", "getOnUserUpdated", "getUseLang", "getPersistedEnvironment", "getGetPersistedEnvironment", "", "Lcom/google/gson/TypeAdapterFactory;", "applicationTypeAdapters", "Ljava/util/List;", "getApplicationTypeAdapters", "()Ljava/util/List;", "Lve0/w;", "customNetworkInterceptors", "getCustomNetworkInterceptors", "Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "listenerHandler", "Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "getListenerHandler$consumer2_appRelease", "()Lcom/ovolab/asw/consumer2/utils/ListenerHandler;", "", "finalizeServicesCreationCount", "I", "getEncryptedKey", "encryptedKey", "getBuildVersion", "()I", "buildVersion", "getBuildName", "buildName", "getEnableAppCheck", "enableAppCheck", "getUserAgent", "userAgent", "getSupportedLanguage", "supportedLanguage", "Companion", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class Consumer {
    public static final String TAG = "ConsumerApp";

    /* JADX INFO: renamed from: apiServices$delegate, reason: from kotlin metadata */
    private final l30.m apiServices;
    private final List<TypeAdapterFactory> applicationTypeAdapters;

    /* JADX INFO: renamed from: configuration$delegate, reason: from kotlin metadata */
    private final l30.m configuration;
    private final Application context;
    private Context contextLang;
    private SupportedEnvironment currentEnvironment;
    private final List<ve0.w> customNetworkInterceptors;
    private Locale deviceDefaultLocale;
    private int finalizeServicesCreationCount;
    public FormManager formManager;
    private String formsFolder;
    private final boolean getPersistedEnvironment;
    private final Gson gson;

    /* JADX INFO: renamed from: guestApiServices$delegate, reason: from kotlin metadata */
    private final l30.m guestApiServices;

    /* JADX INFO: renamed from: guestOauthManager$delegate, reason: from kotlin metadata */
    private final l30.m guestOauthManager;
    private final ListenerHandler<ConsumerAppEvents> listenerHandler;
    private final String localConfigPath;
    private final boolean loggingEnabled;

    /* JADX INFO: renamed from: oauthManager$delegate, reason: from kotlin metadata */
    private final l30.m oauthManager;
    private final z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> onApiCallError;
    private final z30.l<Credentials, l30.j0> onCredentials;
    private final z30.l<Token, l30.j0> onGuestTokenChanged;
    private final z30.a<l30.j0> onInvalidateGuestToken;
    private final z30.a<l30.j0> onInvalidateToken;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithCredentials;
    private final z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> onLoginWithSocialCredentials;
    private final z30.l<SocialCredentials, l30.j0> onSocialCredentials;
    private final z30.l<Token, l30.j0> onTokenChanged;
    private final z30.l<User, l30.j0> onUserUpdated;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestApiAppHeaders;
    private final z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestOAuthAppHeaders;
    private final f70.o0 scope;
    private boolean servicesCreated;
    private final boolean useLang;
    private androidx.view.k0<User> user;
    private VersionChecker versionChecker;

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.app.Consumer$checkVersion$1, reason: invalid class name */
    /* JADX INFO: compiled from: Consumer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.app.Consumer$checkVersion$1", f = "Consumer.kt", l = {479}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return Consumer.this.new AnonymousClass1(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((AnonymousClass1) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.label;
            if (i11 == 0) {
                l30.v.b(obj);
                m00.a configuration = Consumer.this.getConfiguration();
                this.label = 1;
                if (configuration.A(this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.app.Consumer$collectUserChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Consumer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.app.Consumer$collectUserChanges$1", f = "Consumer.kt", l = {177}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class C14421 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {
        int label;

        C14421(Continuation<? super C14421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return Consumer.this.new C14421(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((C14421) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.label;
            if (i11 == 0) {
                l30.v.b(obj);
                UserRepository userRepository = UserRepository.INSTANCE;
                userRepository.init(Consumer.this.getContext(), Consumer.this.getEncryptedKey());
                i70.g gVarZ = i70.i.z(userRepository.getUserState(), kotlin.jvm.internal.o0.c(UserState.Result.class));
                final Consumer consumer = Consumer.this;
                i70.h hVar = new i70.h() { // from class: com.ovolab.asw.consumer2.app.Consumer.collectUserChanges.1.1
                    @Override // i70.h
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((UserState.Result) obj2, (Continuation<? super l30.j0>) continuation);
                    }

                    public final Object emit(UserState.Result result, Continuation<? super l30.j0> continuation) {
                        consumer.getUser().l(result.getUser());
                        return l30.j0.f45804a;
                    }
                };
                this.label = 1;
                if (gVarZ.collect(hVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.app.Consumer$onCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Consumer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.app.Consumer$onCreate$1", f = "Consumer.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class C14431 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {
        int label;

        C14431(Continuation<? super C14431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return Consumer.this.new C14431(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((C14431) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            AppCheckUtilsKt.installAppCheckProvider(Consumer.this.getContext());
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.app.Consumer$onCreate$2, reason: invalid class name */
    /* JADX INFO: compiled from: Consumer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.app.Consumer$onCreate$2", f = "Consumer.kt", l = {339}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass2 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return Consumer.this.new AnonymousClass2(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((AnonymousClass2) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.label;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<a.AbstractC0717a> p0VarQ = Consumer.this.getConfiguration().q();
                final Consumer consumer = Consumer.this;
                i70.h<? super a.AbstractC0717a> hVar = new i70.h() { // from class: com.ovolab.asw.consumer2.app.Consumer.onCreate.2.1
                    @Override // i70.h
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((a.AbstractC0717a) obj2, (Continuation<? super l30.j0>) continuation);
                    }

                    public final Object emit(a.AbstractC0717a abstractC0717a, Continuation<? super l30.j0> continuation) {
                        if (kotlin.jvm.internal.s.e(abstractC0717a, a.AbstractC0717a.C0718a.f48937a)) {
                            consumer.onConfigurationLoadCompleted();
                        } else if (kotlin.jvm.internal.s.e(abstractC0717a, a.AbstractC0717a.b.f48938a)) {
                            consumer.onConfigurationReadable();
                        }
                        return l30.j0.f45804a;
                    }
                };
                this.label = 1;
                if (p0VarQ.collect(hVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.app.Consumer$onCreate$3, reason: invalid class name */
    /* JADX INFO: compiled from: Consumer.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.asw.consumer2.app.Consumer$onCreate$3", f = "Consumer.kt", l = {349}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass3 extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return Consumer.this.new AnonymousClass3(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((AnonymousClass3) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.label;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0<a.AbstractC0717a> p0VarX = Consumer.this.getConfiguration().x();
                final Consumer consumer = Consumer.this;
                i70.h<? super a.AbstractC0717a> hVar = new i70.h() { // from class: com.ovolab.asw.consumer2.app.Consumer.onCreate.3.1
                    @Override // i70.h
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((a.AbstractC0717a) obj2, (Continuation<? super l30.j0>) continuation);
                    }

                    public final Object emit(a.AbstractC0717a abstractC0717a, Continuation<? super l30.j0> continuation) {
                        if (kotlin.jvm.internal.s.e(abstractC0717a, a.AbstractC0717a.C0718a.f48937a)) {
                            consumer.onVersionConfigurationLoadCompleted();
                        }
                        return l30.j0.f45804a;
                    }
                };
                this.label = 1;
                if (p0VarX.collect(hVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public Consumer(Application context) {
        kotlin.jvm.internal.s.i(context, "context");
        this.context = context;
        this.scope = f70.p0.b();
        this.user = new androidx.view.k0<>();
        this.oauthManager = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.c
            @Override // z30.a
            public final Object invoke() {
                return Consumer.oauthManager_delegate$lambda$0(this.f21289a);
            }
        });
        this.guestOauthManager = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.f
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestOauthManager_delegate$lambda$1(this.f21294a);
            }
        });
        this.apiServices = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.g
            @Override // z30.a
            public final Object invoke() {
                return Consumer.apiServices_delegate$lambda$7(this.f21295a);
            }
        });
        this.guestApiServices = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.h
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestApiServices_delegate$lambda$12(this.f21296a);
            }
        });
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.s.h(locale, "getDefault(...)");
        this.deviceDefaultLocale = locale;
        this.localConfigPath = "config.json";
        this.configuration = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.app.i
            @Override // z30.a
            public final Object invoke() {
                return Consumer.configuration_delegate$lambda$14(this.f21297a);
            }
        });
        collectUserChanges();
        this.formsFolder = "forms";
        this.gson = new Gson();
        this.onTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.j
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Consumer.onTokenChanged$lambda$15(this.f21299a, (Token) obj);
            }
        };
        this.onGuestTokenChanged = new z30.l() { // from class: com.ovolab.asw.consumer2.app.k
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Consumer.onGuestTokenChanged$lambda$16(this.f21301a, (Token) obj);
            }
        };
        this.onInvalidateToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.m
            @Override // z30.a
            public final Object invoke() {
                return Consumer.onInvalidateToken$lambda$17(this.f21305a);
            }
        };
        this.onInvalidateGuestToken = new z30.a() { // from class: com.ovolab.asw.consumer2.app.n
            @Override // z30.a
            public final Object invoke() {
                return Consumer.onInvalidateGuestToken$lambda$18(this.f21308a);
            }
        };
        this.onCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.o
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Consumer.onCredentials$lambda$20(this.f21311a, (Credentials) obj);
            }
        };
        this.onSocialCredentials = new z30.l() { // from class: com.ovolab.asw.consumer2.app.d
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Consumer.onSocialCredentials$lambda$21(this.f21290a, (SocialCredentials) obj);
            }
        };
        this.onUserUpdated = new z30.l() { // from class: com.ovolab.asw.consumer2.app.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Consumer.onUserUpdated$lambda$22(this.f21292a, (User) obj);
            }
        };
        this.useLang = true;
        this.getPersistedEnvironment = true;
        this.customNetworkInterceptors = kotlin.collections.u.n();
        this.listenerHandler = new ListenerHandler<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiManager apiServices_delegate$lambda$7(final Consumer consumer) {
        OAuthManager oauthManager = consumer.getOauthManager();
        z30.l<Credentials, l30.j0> onCredentials = consumer.getOnCredentials();
        z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> onApiCallError = consumer.getOnApiCallError();
        z30.l<User, l30.j0> onUserUpdated = consumer.getOnUserUpdated();
        z30.l<Token, l30.j0> onTokenChanged = consumer.getOnTokenChanged();
        z30.a<l30.j0> onInvalidateToken = consumer.getOnInvalidateToken();
        ApiManagerType apiManagerType = ApiManagerType.DEFAULT;
        List<TypeAdapterFactory> applicationTypeAdapters = consumer.getApplicationTypeAdapters();
        List<ve0.w> customNetworkInterceptors = consumer.getCustomNetworkInterceptors();
        z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestApiAppHeaders = consumer.getRequestApiAppHeaders();
        return new ApiManager(new z30.a() { // from class: com.ovolab.asw.consumer2.app.t
            @Override // z30.a
            public final Object invoke() {
                return Consumer.apiServices_delegate$lambda$7$lambda$2(this.f21326a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.u
            @Override // z30.a
            public final Object invoke() {
                return Consumer.apiServices_delegate$lambda$7$lambda$3(this.f21327a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.v
            @Override // z30.a
            public final Object invoke() {
                return Consumer.apiServices_delegate$lambda$7$lambda$4(this.f21328a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.w
            @Override // z30.a
            public final Object invoke() {
                return Consumer.apiServices_delegate$lambda$7$lambda$5(this.f21337a);
            }
        }, oauthManager, new z30.p() { // from class: com.ovolab.asw.consumer2.app.b
            @Override // z30.p
            public final Object invoke(Object obj, Object obj2) {
                return Consumer.apiServices_delegate$lambda$7$lambda$6(this.f21288a, (String) obj, (String) obj2);
            }
        }, onCredentials, onUserUpdated, onTokenChanged, onInvalidateToken, consumer.getOnLoginWithCredentials(), consumer.getOnLoginWithSocialCredentials(), apiManagerType, onApiCallError, applicationTypeAdapters, customNetworkInterceptors, requestApiAppHeaders, consumer.context, consumer.getEncryptedKey(), consumer.getLoggingEnabled(), consumer.getUserAgent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apiServices_delegate$lambda$7$lambda$2(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.ApiBaseUrl, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apiServices_delegate$lambda$7$lambda$3(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.BaseSiteId, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apiServices_delegate$lambda$7$lambda$4(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.ApiVersion, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String apiServices_delegate$lambda$7$lambda$5(Consumer consumer) {
        SupportedEnvironment supportedEnvironment = consumer.currentEnvironment;
        if (supportedEnvironment != null) {
            return supportedEnvironment.getCode();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 apiServices_delegate$lambda$7$lambda$6(Consumer consumer, String formId, String formContent) {
        kotlin.jvm.internal.s.i(formId, "formId");
        kotlin.jvm.internal.s.i(formContent, "formContent");
        consumer.getFormManager().updateOrSetFormById(formId, formContent);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ void checkVersion$default(Consumer consumer, VersionChecker.Events events, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkVersion");
        }
        if ((i11 & 1) != 0) {
            events = null;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        consumer.checkVersion(events, z11);
    }

    private final b2 collectUserChanges() {
        return f70.k.d(this.scope, null, null, new C14421(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m00.a configuration_delegate$lambda$14(Consumer consumer) {
        m00.a aVar = new m00.a(consumer.context, consumer.getEncryptedKey(), consumer.getLocalConfigPath(), consumer.getBuildVersion(), consumer.getBuildName(), consumer.getConfigPrefixKey(), consumer.getUserAgent());
        aVar.n();
        return aVar;
    }

    private final void finalizeServiceCreation() {
        try {
            try {
                getApiServices().setToken((Token) this.gson.fromJson(StorageManager.INSTANCE.getToken(this.context), Token.class));
            } catch (Exception unused) {
                StorageManager.INSTANCE.removeToken(this.context);
            }
            try {
                getGuestApiServices().setToken((Token) this.gson.fromJson(StorageManager.INSTANCE.getGuestToken(this.context), Token.class));
            } catch (Exception unused2) {
                StorageManager.INSTANCE.removeGuestToken(this.context);
            }
            this.servicesCreated = true;
            this.listenerHandler.notify(new z30.l() { // from class: com.ovolab.asw.consumer2.app.a
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return Consumer.finalizeServiceCreation$lambda$23((ConsumerAppEvents) obj);
                }
            });
            this.finalizeServicesCreationCount = 0;
            if (getLoggingEnabled()) {
                Log.d("ConsumerApp", "Service created");
            }
        } catch (NullPointerException e11) {
            if (getLoggingEnabled()) {
                Log.e("ConsumerApp", "Error creating service " + e11);
            }
            if (this.finalizeServicesCreationCount <= 3) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.ovolab.asw.consumer2.app.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        Consumer.finalizeServiceCreation$lambda$24(this.f21303a);
                    }
                }, 500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 finalizeServiceCreation$lambda$23(ConsumerAppEvents it) {
        kotlin.jvm.internal.s.i(it, "it");
        it.onServiceInitCompleted();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finalizeServiceCreation$lambda$24(Consumer consumer) {
        consumer.finalizeServicesCreationCount++;
        consumer.finalizeServiceCreation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ApiManager guestApiServices_delegate$lambda$12(final Consumer consumer) {
        OAuthManager guestOauthManager = consumer.getGuestOauthManager();
        z30.l<Token, l30.j0> onGuestTokenChanged = consumer.getOnGuestTokenChanged();
        z30.a<l30.j0> onInvalidateGuestToken = consumer.getOnInvalidateGuestToken();
        z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> onApiCallError = consumer.getOnApiCallError();
        ApiManagerType apiManagerType = ApiManagerType.GUEST;
        List<TypeAdapterFactory> applicationTypeAdapters = consumer.getApplicationTypeAdapters();
        List<ve0.w> customNetworkInterceptors = consumer.getCustomNetworkInterceptors();
        z30.q<String, String, Continuation<? super Map<String, String>>, Object> requestApiAppHeaders = consumer.getRequestApiAppHeaders();
        return new ApiManager(new z30.a() { // from class: com.ovolab.asw.consumer2.app.p
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestApiServices_delegate$lambda$12$lambda$8(this.f21314a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.q
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestApiServices_delegate$lambda$12$lambda$9(this.f21317a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.r
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestApiServices_delegate$lambda$12$lambda$10(this.f21320a);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.app.s
            @Override // z30.a
            public final Object invoke() {
                return Consumer.guestApiServices_delegate$lambda$12$lambda$11(this.f21323a);
            }
        }, guestOauthManager, null, null, null, onGuestTokenChanged, onInvalidateGuestToken, consumer.getOnLoginWithCredentials(), consumer.getOnLoginWithSocialCredentials(), apiManagerType, onApiCallError, applicationTypeAdapters, customNetworkInterceptors, requestApiAppHeaders, consumer.context, consumer.getEncryptedKey(), consumer.getLoggingEnabled(), consumer.getUserAgent(), 224, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String guestApiServices_delegate$lambda$12$lambda$10(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.ApiVersion, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String guestApiServices_delegate$lambda$12$lambda$11(Consumer consumer) {
        SupportedEnvironment supportedEnvironment = consumer.currentEnvironment;
        if (supportedEnvironment != null) {
            return supportedEnvironment.getCode();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String guestApiServices_delegate$lambda$12$lambda$8(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.ApiBaseUrl, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String guestApiServices_delegate$lambda$12$lambda$9(Consumer consumer) {
        return (String) consumer.requireConfigValue(ConfigKey.BaseSiteId, consumer.getUseLang());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthManager guestOauthManager_delegate$lambda$1(Consumer consumer) {
        return new OAuthManager((String) consumer.requireConfigValue(ConfigKey.ApiBaseUrl, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.BaseSiteId, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.ClientIdKey, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.ClientSecret, consumer.getUseLang()), consumer.getOnGuestTokenChanged(), null, null, consumer.getEncryptedKey(), consumer.context, ApiManagerType.GUEST, consumer.getCustomNetworkInterceptors(), consumer.getLoggingEnabled(), consumer.getOnApiCallError(), consumer.getRequestOAuthAppHeaders(), 96, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OAuthManager oauthManager_delegate$lambda$0(Consumer consumer) {
        return new OAuthManager((String) consumer.requireConfigValue(ConfigKey.ApiBaseUrl, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.BaseSiteId, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.ClientIdKey, consumer.getUseLang()), (String) consumer.requireConfigValue(ConfigKey.ClientSecret, consumer.getUseLang()), consumer.getOnTokenChanged(), consumer.getOnCredentials(), consumer.getOnSocialCredentials(), consumer.getEncryptedKey(), consumer.context, ApiManagerType.DEFAULT, consumer.getCustomNetworkInterceptors(), consumer.getLoggingEnabled(), consumer.getOnApiCallError(), consumer.getRequestOAuthAppHeaders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onCredentials$lambda$20(Consumer consumer, Credentials credentials) {
        Credentials credentials2;
        StorageManager storageManager = StorageManager.INSTANCE;
        Credentials credentials3 = storageManager.getCredentials(consumer.context, consumer.getEncryptedKey(), consumer.getLoggingEnabled());
        if (credentials != null) {
            if (credentials.getUsername() == null || credentials.getPassword() != null) {
                credentials2 = credentials;
            } else {
                credentials2 = new Credentials(credentials.getUsername(), credentials3 != null ? credentials3.getPassword() : null);
            }
            if (credentials.getPassword() != null && credentials.getUsername() == null) {
                credentials2 = new Credentials(credentials3 != null ? credentials3.getUsername() : null, credentials.getPassword());
            }
            credentials = credentials2;
        }
        storageManager.saveCredentials(consumer.context, credentials, consumer.getEncryptedKey());
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onGuestTokenChanged$lambda$16(Consumer consumer, Token token) {
        Token tokenSaveTokenExpirationDate = consumer.saveTokenExpirationDate(token);
        StorageManager.INSTANCE.saveGuestToken(consumer.context, tokenSaveTokenExpirationDate);
        consumer.getGuestApiServices().setToken(tokenSaveTokenExpirationDate);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateGuestToken$lambda$18(Consumer consumer) {
        consumer.getGuestApiServices().invalidateToken();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onInvalidateToken$lambda$17(Consumer consumer) {
        consumer.getApiServices().invalidateToken();
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onSocialCredentials$lambda$21(Consumer consumer, SocialCredentials socialCredentials) {
        if (socialCredentials != null) {
            StorageManager.INSTANCE.saveSocialCredentials(consumer.context, socialCredentials, consumer.getEncryptedKey());
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onTokenChanged$lambda$15(Consumer consumer, Token token) {
        Token tokenSaveTokenExpirationDate = consumer.saveTokenExpirationDate(token);
        StorageManager.INSTANCE.saveToken(consumer.context, tokenSaveTokenExpirationDate);
        consumer.getApiServices().setToken(tokenSaveTokenExpirationDate);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 onUserUpdated$lambda$22(Consumer consumer, User user) {
        UserRepository.INSTANCE.writeUser(consumer.context, user, consumer.getEncryptedKey());
        return l30.j0.f45804a;
    }

    public static /* synthetic */ Object requireConfigValue$default(Consumer consumer, ConfigKey configKey, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requireConfigValue");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return consumer.requireConfigValue(configKey, z11);
    }

    private final Token saveTokenExpirationDate(Token token) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(13, token != null ? token.getExpiresIn() : 0);
        if (token != null) {
            token.setExpirationDate(calendar.getTime());
        }
        return token;
    }

    private final void updateServicesConfig() {
        OAuthManager oauthManager = getOauthManager();
        ConfigKey configKey = ConfigKey.ApiBaseUrl;
        String str = (String) requireConfigValue(configKey, getUseLang());
        ConfigKey configKey2 = ConfigKey.BaseSiteId;
        String str2 = (String) requireConfigValue(configKey2, getUseLang());
        ConfigKey configKey3 = ConfigKey.ClientIdKey;
        String str3 = (String) requireConfigValue(configKey3, getUseLang());
        ConfigKey configKey4 = ConfigKey.ClientSecret;
        oauthManager.updateServicesConfig(str, str2, str3, (String) requireConfigValue(configKey4, getUseLang()));
        getGuestOauthManager().updateServicesConfig((String) requireConfigValue(configKey, getUseLang()), (String) requireConfigValue(configKey2, getUseLang()), (String) requireConfigValue(configKey3, getUseLang()), (String) requireConfigValue(configKey4, getUseLang()));
        getApiServices().updateServicesConfig();
        getGuestApiServices().updateServicesConfig();
    }

    public final boolean areServicesInitialized() {
        return isConfigurationReady();
    }

    public final void checkVersion(VersionChecker.Events events, boolean refresh) {
        VersionChecker versionChecker = this.versionChecker;
        if (versionChecker != null) {
            versionChecker.setCheckEvents(events);
        }
        if (refresh) {
            VersionChecker versionChecker2 = this.versionChecker;
            if (versionChecker2 != null) {
                versionChecker2.setCheckVersionWhenLoaded(true);
            }
            f70.k.d(this.scope, null, null, new AnonymousClass1(null), 3, null);
            return;
        }
        if (!kotlin.jvm.internal.s.e(getConfiguration().x().getValue(), a.AbstractC0717a.C0718a.f48937a)) {
            VersionChecker versionChecker3 = this.versionChecker;
            if (versionChecker3 != null) {
                versionChecker3.setCheckVersionWhenLoaded(true);
                return;
            }
            return;
        }
        p00.b versionConfig = getConfiguration().getVersionConfig();
        String strJ = versionConfig != null ? p00.b.j(versionConfig, "AppStoreURL", null, 2, null) : null;
        p00.b versionConfig2 = getConfiguration().getVersionConfig();
        ArrayList<LinkedTreeMap<String, Object>> arrayList = versionConfig2 != null ? (ArrayList) p00.b.n(versionConfig2, "Versions", null, 2, null) : null;
        VersionChecker versionChecker4 = this.versionChecker;
        if (versionChecker4 != null) {
            versionChecker4.checkVersion(strJ, arrayList);
        }
    }

    public final ApiManager getApiServices() {
        return (ApiManager) this.apiServices.getValue();
    }

    protected List<TypeAdapterFactory> getApplicationTypeAdapters() {
        return this.applicationTypeAdapters;
    }

    public abstract String getBuildName();

    public abstract int getBuildVersion();

    public String getConfigPrefixKey() {
        if (getSandbox()) {
            return "Sandbox";
        }
        return null;
    }

    public final <T, E extends Enum<E>> T getConfigValue(E configKey) {
        kotlin.jvm.internal.s.i(configKey, "configKey");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + configKey.name());
        }
        return (T) m00.a.v(getConfiguration(), configKey.name(), null, 2, null);
    }

    public final m00.a getConfiguration() {
        return (m00.a) this.configuration.getValue();
    }

    public final String getConfigurationString(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return m00.a.s(getConfiguration(), key, null, 2, null);
    }

    public final String getConfigurationStringFromTree(String key, String treeName) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(treeName, "treeName");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return getConfiguration().r(key, treeName);
    }

    public final <T> T getConfigurationValue(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return (T) m00.a.v(getConfiguration(), key, null, 2, null);
    }

    public final Application getContext() {
        return this.context;
    }

    protected final Context getContextLang() {
        return this.contextLang;
    }

    public final SupportedEnvironment getCurrentEnvironment() {
        return this.currentEnvironment;
    }

    protected List<ve0.w> getCustomNetworkInterceptors() {
        return this.customNetworkInterceptors;
    }

    public final Locale getDeviceDefaultLocale() {
        return this.deviceDefaultLocale;
    }

    public abstract boolean getEnableAppCheck();

    public abstract String getEncryptedKey();

    public final FormManager getFormManager() {
        FormManager formManager = this.formManager;
        if (formManager != null) {
            return formManager;
        }
        kotlin.jvm.internal.s.y("formManager");
        return null;
    }

    public final String getFormsFolder() {
        return this.formsFolder;
    }

    public final <T> T getGenericConfigurationValue(String key, String node) {
        kotlin.jvm.internal.s.i(key, "key");
        kotlin.jvm.internal.s.i(node, "node");
        return (T) getConfiguration().u(key, node);
    }

    protected boolean getGetPersistedEnvironment() {
        return this.getPersistedEnvironment;
    }

    public final ApiManager getGuestApiServices() {
        return (ApiManager) this.guestApiServices.getValue();
    }

    public final OAuthManager getGuestOauthManager() {
        return (OAuthManager) this.guestOauthManager.getValue();
    }

    public final String getLangConfigurationString(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment supportedEnvironment = this.currentEnvironment;
        String configKey = supportedEnvironment != null ? supportedEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getConfigurationValue " + key);
        }
        return getConfiguration().r(key, configKey);
    }

    protected final <T> T getLangConfigurationValue(ConfigKey key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment supportedEnvironment = this.currentEnvironment;
        String configKey = supportedEnvironment != null ? supportedEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getLangConfigurationValue [" + configKey + "] - " + key.name());
        }
        return (T) getConfiguration().u(key.name(), configKey);
    }

    public final ListenerHandler<ConsumerAppEvents> getListenerHandler$consumer2_appRelease() {
        return this.listenerHandler;
    }

    public String getLocalConfigPath() {
        return this.localConfigPath;
    }

    public boolean getLoggingEnabled() {
        return this.loggingEnabled;
    }

    public final OAuthManager getOauthManager() {
        return (OAuthManager) this.oauthManager.getValue();
    }

    public z30.q<ve0.b0, ve0.d0, Throwable, l30.j0> getOnApiCallError() {
        return this.onApiCallError;
    }

    public z30.l<Credentials, l30.j0> getOnCredentials() {
        return this.onCredentials;
    }

    public z30.l<Token, l30.j0> getOnGuestTokenChanged() {
        return this.onGuestTokenChanged;
    }

    public z30.a<l30.j0> getOnInvalidateGuestToken() {
        return this.onInvalidateGuestToken;
    }

    public z30.a<l30.j0> getOnInvalidateToken() {
        return this.onInvalidateToken;
    }

    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithCredentials() {
        return this.onLoginWithCredentials;
    }

    public z30.l<ResponseApi<Token, gk0.y<Token>>, l30.j0> getOnLoginWithSocialCredentials() {
        return this.onLoginWithSocialCredentials;
    }

    public z30.l<SocialCredentials, l30.j0> getOnSocialCredentials() {
        return this.onSocialCredentials;
    }

    public z30.l<Token, l30.j0> getOnTokenChanged() {
        return this.onTokenChanged;
    }

    public z30.l<User, l30.j0> getOnUserUpdated() {
        return this.onUserUpdated;
    }

    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestApiAppHeaders() {
        return this.requestApiAppHeaders;
    }

    public z30.q<String, String, Continuation<? super Map<String, String>>, Object> getRequestOAuthAppHeaders() {
        return this.requestOAuthAppHeaders;
    }

    public boolean getSandbox() {
        return false;
    }

    public final boolean getServicesCreated() {
        return this.servicesCreated;
    }

    public abstract List<SupportedEnvironment> getSupportedLanguage();

    public boolean getUseLang() {
        return this.useLang;
    }

    public final androidx.view.k0<User> getUser() {
        return this.user;
    }

    public abstract String getUserAgent();

    public final VersionChecker getVersionChecker() {
        return this.versionChecker;
    }

    public final boolean isConfigurationReady() {
        return kotlin.jvm.internal.s.e(getConfiguration().q().getValue(), a.AbstractC0717a.b.f48938a) || kotlin.jvm.internal.s.e(getConfiguration().q().getValue(), a.AbstractC0717a.C0718a.f48937a);
    }

    public void onConfigurationLoadCompleted() {
        finalizeServiceCreation();
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "onConfigurationLoadCompleted");
        }
    }

    public void onConfigurationReadable() {
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "onConfigurationReadable");
        }
    }

    public final void onCreate() {
        if (getEnableAppCheck()) {
            f70.k.d(this.scope, e1.b(), null, new C14431(null), 2, null);
        }
        this.versionChecker = new VersionChecker(this.context, getBuildVersion());
        setCurrentEnvironment(LocaleAppExtKt.getStartingEnvironment(this, getGetPersistedEnvironment()));
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "startingEnvironment: " + this.currentEnvironment);
        }
        this.user.n((User) this.gson.fromJson(StorageManager.INSTANCE.getData(this.context, StorageManager.USER_KEY, getEncryptedKey()), User.class));
        f70.k.d(this.scope, e1.b(), null, new AnonymousClass2(null), 2, null);
        f70.k.d(this.scope, e1.b(), null, new AnonymousClass3(null), 2, null);
    }

    public void onEnvironmentChanged(SupportedEnvironment supportedEnvironment) {
        kotlin.jvm.internal.s.i(supportedEnvironment, "supportedEnvironment");
        LocaleHelper localeHelper = LocaleHelper.INSTANCE;
        String country = LocaleHelper.getLanguage$default(localeHelper, this.context, false, 2, null).getCountry();
        if (supportedEnvironment.getOverrideLocale()) {
            this.contextLang = localeHelper.setLocale(this.context, supportedEnvironment.getLang(), supportedEnvironment.getCountry());
        } else {
            localeHelper.persist(this.context, supportedEnvironment.getLang(), supportedEnvironment.getCountry());
        }
        Application application = this.context;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.formsFolder);
        sb2.append('/');
        SupportedEnvironment supportedEnvironment2 = this.currentEnvironment;
        sb2.append(supportedEnvironment2 != null ? supportedEnvironment2.getLangCountry() : null);
        setFormManager(new FormManager(application, sb2.toString()));
        if (isConfigurationReady()) {
            if (kotlin.jvm.internal.s.e(country, supportedEnvironment.getCountry())) {
                getApiServices().setLanguage(supportedEnvironment.getCode());
            } else {
                StorageManager storageManager = StorageManager.INSTANCE;
                storageManager.removeCredentials(this.context);
                storageManager.removeSocialCredentials(this.context);
                storageManager.removeToken(this.context);
                storageManager.removeGuestToken(this.context);
                updateServicesConfig();
                finalizeServiceCreation();
                getOnUserUpdated().invoke(null);
            }
            androidx.view.k0<User> k0Var = this.user;
            k0Var.l(k0Var.e());
        }
    }

    public void onVersionConfigurationLoadCompleted() {
        VersionChecker versionChecker = this.versionChecker;
        if (versionChecker != null && versionChecker.getCheckVersionWhenLoaded()) {
            p00.b versionConfig = getConfiguration().getVersionConfig();
            String strJ = versionConfig != null ? p00.b.j(versionConfig, "AppStoreURL", null, 2, null) : null;
            p00.b versionConfig2 = getConfiguration().getVersionConfig();
            ArrayList<LinkedTreeMap<String, Object>> arrayList = versionConfig2 != null ? (ArrayList) p00.b.n(versionConfig2, "Versions", null, 2, null) : null;
            VersionChecker versionChecker2 = this.versionChecker;
            if (versionChecker2 != null) {
                versionChecker2.checkVersion(strJ, arrayList);
            }
        }
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "onVersionConfigurationLoadCompleted");
        }
    }

    public final void registerListener(ConsumerAppEvents listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        this.listenerHandler.registerListener(listener);
        if (this.servicesCreated) {
            listener.onServiceInitCompleted();
        }
    }

    public final <T> T requireConfigValue(ConfigKey configKey, boolean useLang) {
        kotlin.jvm.internal.s.i(configKey, "configKey");
        if (useLang) {
            T t11 = (T) getLangConfigurationValue(configKey);
            kotlin.jvm.internal.s.f(t11);
            return t11;
        }
        T t12 = (T) getConfiguration().t(configKey);
        kotlin.jvm.internal.s.f(t12);
        return t12;
    }

    protected final void setContextLang(Context context) {
        this.contextLang = context;
    }

    public final void setCurrentEnvironment(SupportedEnvironment supportedEnvironment) {
        this.currentEnvironment = supportedEnvironment;
        if (supportedEnvironment != null) {
            onEnvironmentChanged(supportedEnvironment);
        }
    }

    public final void setDeviceDefaultLocale(Locale locale) {
        kotlin.jvm.internal.s.i(locale, "<set-?>");
        this.deviceDefaultLocale = locale;
    }

    public final void setFormManager(FormManager formManager) {
        kotlin.jvm.internal.s.i(formManager, "<set-?>");
        this.formManager = formManager;
    }

    public final void setFormsFolder(String str) {
        kotlin.jvm.internal.s.i(str, "<set-?>");
        this.formsFolder = str;
    }

    public final void setServicesCreated(boolean z11) {
        this.servicesCreated = z11;
    }

    public final void setUser(androidx.view.k0<User> k0Var) {
        kotlin.jvm.internal.s.i(k0Var, "<set-?>");
        this.user = k0Var;
    }

    public final void setVersionChecker(VersionChecker versionChecker) {
        this.versionChecker = versionChecker;
    }

    public final void unRegisterListener(ConsumerAppEvents listener) {
        kotlin.jvm.internal.s.i(listener, "listener");
        this.listenerHandler.unRegisterListener(listener);
    }

    protected final <T> T getLangConfigurationValue(String key) {
        kotlin.jvm.internal.s.i(key, "key");
        SupportedEnvironment supportedEnvironment = this.currentEnvironment;
        String configKey = supportedEnvironment != null ? supportedEnvironment.getConfigKey() : null;
        kotlin.jvm.internal.s.f(configKey);
        if (getLoggingEnabled()) {
            Log.d("ConsumerApp", "getLangConfigurationValue [" + configKey + "] - " + key);
        }
        return (T) getConfiguration().u(key, configKey);
    }
}
