package com.ovolab.aswgandalf.repository;

import android.content.Context;
import com.adyen.threeds2.R;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ovolab.aswgandalf.model.GandalfResponse;
import com.ovolab.aswgandalf.repository.model.ResponseWithCache;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import wy.GandalfCMessagesResponse;
import xy.GandalfMultipleHPResponse;

/* JADX INFO: compiled from: GandalfRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ&\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0019\u0010\u0015J&\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u001c\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"Lcom/ovolab/aswgandalf/repository/e;", "Lcom/ovolab/aswgandalf/repository/c;", "Landroid/content/Context;", "context", "Lcom/ovolab/aswgandalf/repository/d;", "gandalfGson", "Lcom/ovolab/aswgandalf/repository/h;", "simpleGson", "Lyy/a;", "gandalfLocalDataSource", "Lzy/a;", "gandalfRemoteDataSource", "<init>", "(Landroid/content/Context;Lcom/ovolab/aswgandalf/repository/d;Lcom/ovolab/aswgandalf/repository/h;Lyy/a;Lzy/a;)V", "", "url", "Lcom/ovolab/aswgandalf/repository/b;", "policy", "Lcom/ovolab/aswgandalf/repository/model/ResponseWithCache;", "Lcom/ovolab/aswgandalf/model/GandalfResponse;", "f", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/repository/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxy/b;", "e", "Lwy/b;", "d", "", "Lcom/ovolab/aswgandalf/model/GandalfMapping;", "g", "c", "Landroid/content/Context;", "Lcom/ovolab/aswgandalf/repository/d;", "Lcom/ovolab/aswgandalf/repository/h;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final GandalfGson gandalfGson;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final SimpleGson simpleGson;

    /* JADX INFO: compiled from: GandalfRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.ovolab.aswgandalf.repository.GandalfRepository", f = "GandalfRepository.kt", l = {R.styleable.AppCompatTheme_panelBackground}, m = "getMappings", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f21511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f21512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f21514d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21516f;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f21514d = obj;
            this.f21516f |= Integer.MIN_VALUE;
            return e.this.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: GandalfRepository.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001¨\u0006\u0005"}, d2 = {"com/ovolab/aswgandalf/repository/e$b", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/google/gson/internal/LinkedTreeMap;", "", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends TypeToken<List<? extends LinkedTreeMap<String, String>>> {
        b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, GandalfGson gandalfGson, SimpleGson simpleGson, yy.a gandalfLocalDataSource, zy.a gandalfRemoteDataSource) {
        super(gandalfLocalDataSource, gandalfRemoteDataSource);
        s.i(context, "context");
        s.i(gandalfGson, "gandalfGson");
        s.i(simpleGson, "simpleGson");
        s.i(gandalfLocalDataSource, "gandalfLocalDataSource");
        s.i(gandalfRemoteDataSource, "gandalfRemoteDataSource");
        this.context = context;
        this.gandalfGson = gandalfGson;
        this.simpleGson = simpleGson;
    }

    public final Object d(String str, CachePolicy cachePolicy, Continuation<? super ResponseWithCache<GandalfCMessagesResponse>> continuation) {
        return b(this.context, str, cachePolicy, GandalfCMessagesResponse.class, this.simpleGson.getGson(), continuation);
    }

    public final Object e(String str, CachePolicy cachePolicy, Continuation<? super ResponseWithCache<GandalfMultipleHPResponse>> continuation) {
        return b(this.context, str, cachePolicy, GandalfMultipleHPResponse.class, this.simpleGson.getGson(), continuation);
    }

    public final Object f(String str, CachePolicy cachePolicy, Continuation<? super ResponseWithCache<GandalfResponse>> continuation) {
        return b(this.context, str, cachePolicy, GandalfResponse.class, this.gandalfGson.getGson(), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r9, com.ovolab.aswgandalf.repository.CachePolicy r10, kotlin.coroutines.Continuation<? super java.util.List<com.ovolab.aswgandalf.model.GandalfMapping>> r11) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.aswgandalf.repository.e.g(java.lang.String, com.ovolab.aswgandalf.repository.b, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
