package v00;

import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000*\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006H\u0086@¢\u0006\u0004\b\t\u0010\n\"\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"T", "", "", "", "c", "(Ljava/lang/Object;)Ljava/util/Map;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "apiCall", "b", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/gson/Gson;", "a", "Lcom/google/gson/Gson;", "()Lcom/google/gson/Gson;", "gson", "criteo_release"}, k = 2, mv = {1, 9, 0})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Gson f77082a = new Gson();

    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"v00/a", "Lcom/google/gson/reflect/TypeToken;", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends TypeToken<Map<String, ? extends Object>> {
    }

    public static final Gson a() {
        return f77082a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object b(z30.l<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super T> r5) {
        /*
            boolean r0 = r5 instanceof v00.c
            if (r0 == 0) goto L13
            r0 = r5
            v00.c r0 = (v00.c) r0
            int r1 = r0.f77084b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77084b = r1
            goto L18
        L13:
            v00.c r0 = new v00.c
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f77083a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f77084b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r5)     // Catch: java.lang.Throwable -> L3e
            return r5
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            l30.v.b(r5)
            r0.f77084b = r3     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L3e
            if (r4 != r1) goto L3d
            return r1
        L3d:
            return r4
        L3e:
            r4 = move-exception
            lk0.a$a r5 = lk0.a.INSTANCE
            java.lang.String r4 = r4.getMessage()
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r5.b(r4, r0)
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: v00.b.b(z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final <T> Map<String, Object> c(T t11) {
        return (Map) a().fromJson(a().toJson(t11), new a().getType());
    }
}
