package zy;

import com.adyen.threeds2.R;
import com.ovolab.aswgandalf.repository.g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;

/* JADX INFO: compiled from: GandalfRemoteDataSource.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lzy/a;", "Lcom/ovolab/aswgandalf/repository/g;", "<init>", "()V", "", "T", "", "url", "Ljava/lang/Class;", "objectClass", "Lcom/google/gson/Gson;", "gson", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "a", "(Ljava/lang/String;Ljava/lang/Class;Lcom/google/gson/Gson;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements g {

    /* JADX INFO: renamed from: zy.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GandalfRemoteDataSource.kt */
    @f(c = "com.ovolab.aswgandalf.repository.remotedatasource.GandalfRemoteDataSource", f = "GandalfRemoteDataSource.kt", l = {20}, m = "fetch", v = 1)
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C1365a<T> extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f93879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f93880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f93881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f93882d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f93884f;

        C1365a(Continuation<? super C1365a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f93882d = obj;
            this.f93884f |= Integer.MIN_VALUE;
            return a.this.a(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.ovolab.aswgandalf.repository.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> java.lang.Object a(java.lang.String r6, java.lang.Class<T> r7, com.google.gson.Gson r8, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<T, gk0.y<T>>> r9) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zy.a.a(java.lang.String, java.lang.Class, com.google.gson.Gson, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
