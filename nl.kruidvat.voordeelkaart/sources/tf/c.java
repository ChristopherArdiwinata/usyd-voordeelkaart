package tf;

import com.adyen.checkout.core.exception.HttpException;
import com.adyen.checkout.core.internal.data.model.ErrorResponseBody;
import com.adyen.checkout.core.internal.data.model.b;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import org.json.JSONArray;
import org.json.JSONObject;
import sf.b;
import x60.r;

/* JADX INFO: compiled from: HttpClientExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aJ\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aP\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0087@¢\u0006\u0004\b\f\u0010\n\u001aj\u0010\u0010\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\r*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00028\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0087@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0003*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001c\u001a\u00020\u001b*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010\u001e\u001a\u00020\u0003*\u00020\u0003H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/adyen/checkout/core/internal/data/model/b;", "T", "Ltf/b;", "", "path", "Lcom/adyen/checkout/core/internal/data/model/b$a;", "responseSerializer", "", "queryParameters", "a", "(Ltf/b;Ljava/lang/String;Lcom/adyen/checkout/core/internal/data/model/b$a;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "R", "body", "requestSerializer", "g", "(Ltf/b;Ljava/lang/String;Lcom/adyen/checkout/core/internal/data/model/b;Lcom/adyen/checkout/core/internal/data/model/b$a;Lcom/adyen/checkout/core/internal/data/model/b$a;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/core/exception/HttpException;", "e", "(Lcom/adyen/checkout/core/exception/HttpException;)Ljava/lang/String;", "Lorg/json/JSONObject;", "h", "(Ljava/lang/String;)Lorg/json/JSONObject;", "", "Ltf/a;", "response", "Ll30/j0;", "f", "(Ljava/lang/Object;Ltf/a;)V", "i", "(Ljava/lang/String;)Ljava/lang/String;", "checkout-core_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: compiled from: HttpClientExt.kt */
    @f(c = "com.adyen.checkout.core.internal.data.api.HttpClientExtKt", f = "HttpClientExt.kt", l = {30}, m = "get")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<T extends com.adyen.checkout.core.internal.data.model.b> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f73700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f73701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f73702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f73703e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f73702d = obj;
            this.f73703e |= Integer.MIN_VALUE;
            return c.a(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: HttpClientExt.kt */
    @f(c = "com.adyen.checkout.core.internal.data.api.HttpClientExtKt", f = "HttpClientExt.kt", l = {45}, m = "getList")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b<T extends com.adyen.checkout.core.internal.data.model.b> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f73705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f73706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f73707d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f73708e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f73707d = obj;
            this.f73708e |= Integer.MIN_VALUE;
            return c.c(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: tf.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpClientExt.kt */
    @f(c = "com.adyen.checkout.core.internal.data.api.HttpClientExtKt", f = "HttpClientExt.kt", l = {R.styleable.AppCompatTheme_dropDownListViewStyle}, m = "post")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1107c<T extends com.adyen.checkout.core.internal.data.model.b, R extends com.adyen.checkout.core.internal.data.model.b> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f73709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f73710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f73711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f73712d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f73713e;

        C1107c(Continuation<? super C1107c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f73712d = obj;
            this.f73713e |= Integer.MIN_VALUE;
            return c.g(null, null, null, null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.adyen.checkout.core.internal.data.model.b> java.lang.Object a(tf.b r16, java.lang.String r17, com.adyen.checkout.core.internal.data.model.b.a<T> r18, java.util.Map<java.lang.String, java.lang.String> r19, kotlin.coroutines.Continuation<? super T> r20) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tf.c.a(tf.b, java.lang.String, com.adyen.checkout.core.internal.data.model.b$a, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b(tf.b bVar, String str, b.a aVar, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return a(bVar, str, aVar, map, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.adyen.checkout.core.internal.data.model.b> java.lang.Object c(tf.b r16, java.lang.String r17, com.adyen.checkout.core.internal.data.model.b.a<T> r18, java.util.Map<java.lang.String, java.lang.String> r19, kotlin.coroutines.Continuation<? super java.util.List<? extends T>> r20) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tf.c.c(tf.b, java.lang.String, com.adyen.checkout.core.internal.data.model.b$a, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object d(tf.b bVar, String str, b.a aVar, Map map, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            map = r0.i();
        }
        return c(bVar, str, aVar, map, continuation);
    }

    private static final String e(HttpException httpException) {
        if (httpException.getErrorBody() != null) {
            return com.adyen.checkout.core.internal.data.model.a.j(ErrorResponseBody.SERIALIZER.a(httpException.getErrorBody()));
        }
        return "[" + httpException.getCode() + "] " + httpException.getMessage();
    }

    private static final void f(Object obj, AdyenApiResponse adyenApiResponse) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = obj.getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "response - " + adyenApiResponse.getStatusCode() + " .../" + adyenApiResponse.getPath(), null);
        }
        for (Map.Entry<String, String> entry : adyenApiResponse.b().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sf.a aVar2 = sf.a.VERBOSE;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = obj.getClass().getName();
                s.f(name2);
                String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = r.I0(strC12, "Kt");
                }
                sf.b bVarA2 = companion2.a();
                bVarA2.a(aVar2, "CO." + name2, key + ": " + value, null);
            }
        }
        sf.a aVar3 = sf.a.VERBOSE;
        b.Companion companion3 = sf.b.INSTANCE;
        if (companion3.a().b(aVar3)) {
            String name3 = obj.getClass().getName();
            s.f(name3);
            String strC13 = r.c1(r.g1(name3, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC13.length() != 0) {
                name3 = r.I0(strC13, "Kt");
            }
            companion3.a().a(aVar3, "CO." + name3, i(adyenApiResponse.getBody()), null);
        }
        if (companion3.a().b(aVar3)) {
            String name4 = obj.getClass().getName();
            s.f(name4);
            String strC14 = r.c1(r.g1(name4, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC14.length() != 0) {
                name4 = r.I0(strC14, "Kt");
            }
            companion3.a().a(aVar3, "CO." + name4, "response - END", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.adyen.checkout.core.internal.data.model.b, R extends com.adyen.checkout.core.internal.data.model.b> java.lang.Object g(tf.b r17, java.lang.String r18, T r19, com.adyen.checkout.core.internal.data.model.b.a<T> r20, com.adyen.checkout.core.internal.data.model.b.a<R> r21, java.util.Map<java.lang.String, java.lang.String> r22, kotlin.coroutines.Continuation<? super R> r23) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tf.c.g(tf.b, java.lang.String, com.adyen.checkout.core.internal.data.model.b, com.adyen.checkout.core.internal.data.model.b$a, com.adyen.checkout.core.internal.data.model.b$a, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final JSONObject h(String str) {
        return str.length() == 0 ? new JSONObject() : new JSONObject(str);
    }

    private static final String i(String str) {
        return r.V(str, "{", false, 2, null) ? com.adyen.checkout.core.internal.data.model.a.j(new JSONObject(str)) : r.V(str, "[", false, 2, null) ? com.adyen.checkout.core.internal.data.model.a.i(new JSONArray(str)) : str;
    }
}
