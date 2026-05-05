package u9;

import com.adyen.threeds2.R;
import i70.r0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: InvalidationTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lu9/l;", "", "", "size", "<init>", "(I)V", "", "tableIds", "Ll30/j0;", "b", "(Ljava/util/Set;)V", "Li70/h;", "", "collector", "", "a", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Li70/b0;", "Li70/b0;", "versions", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<int[]> versions;

    /* JADX INFO: compiled from: InvalidationTracker.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.ObservedTableVersions", f = "InvalidationTracker.kt", l = {602}, m = "collect")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f75521a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f75523c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f75521a = obj;
            this.f75523c |= Integer.MIN_VALUE;
            return l.this.a(null, this);
        }
    }

    public l(int i11) {
        this.versions = r0.a(new int[i11]);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(i70.h<? super int[]> r5, kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof u9.l.a
            if (r0 == 0) goto L13
            r0 = r6
            u9.l$a r0 = (u9.l.a) r0
            int r1 = r0.f75523c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f75523c = r1
            goto L18
        L13:
            u9.l$a r0 = new u9.l$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f75521a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f75523c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            l30.v.b(r6)
            goto L3f
        L31:
            l30.v.b(r6)
            i70.b0<int[]> r6 = r4.versions
            r0.f75523c = r3
            java.lang.Object r5 = r6.collect(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: u9.l.a(i70.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(Set<Integer> tableIds) {
        int[] value;
        int[] iArr;
        kotlin.jvm.internal.s.i(tableIds, "tableIds");
        if (tableIds.isEmpty()) {
            return;
        }
        i70.b0<int[]> b0Var = this.versions;
        do {
            value = b0Var.getValue();
            int[] iArr2 = value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                iArr[i11] = tableIds.contains(Integer.valueOf(i11)) ? iArr2[i11] + 1 : iArr2[i11];
            }
        } while (!b0Var.d(value, iArr));
    }
}
