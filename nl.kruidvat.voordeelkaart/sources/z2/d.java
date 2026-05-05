package z2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lz2/d;", "Lz2/a;", "<init>", "()V", "Lu4/g;", "rect", "Ll30/j0;", "a", "(Lu4/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lb4/c;", "Lz2/h;", "Lb4/c;", "e", "()Lb4/c;", "nodes", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class d implements z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b4.c<h> nodes = new b4.c<>(new h[16], 0);

    /* JADX INFO: compiled from: BringIntoViewRequester.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.foundation.relocation.BringIntoViewRequesterImpl", f = "BringIntoViewRequester.kt", l = {102}, m = "bringIntoView", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f91342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f91343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f91344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f91345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f91346e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f91348g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f91346e = obj;
            this.f91348g |= Integer.MIN_VALUE;
            return d.this.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0069 -> B:19:0x006c). Please report as a decompilation issue!!! */
    @Override // z2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(u4.g r9, kotlin.coroutines.Continuation<? super l30.j0> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof z2.d.a
            if (r0 == 0) goto L13
            r0 = r10
            z2.d$a r0 = (z2.d.a) r0
            int r1 = r0.f91348g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f91348g = r1
            goto L18
        L13:
            z2.d$a r0 = new z2.d$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f91346e
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f91348g
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            int r9 = r0.f91345d
            int r2 = r0.f91344c
            java.lang.Object r4 = r0.f91343b
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r5 = r0.f91342a
            u4.g r5 = (u4.g) r5
            l30.v.b(r10)
            r10 = r5
            goto L6c
        L36:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3e:
            l30.v.b(r10)
            b4.c<z2.h> r10 = r8.nodes
            T[] r2 = r10.content
            int r10 = r10.getSize()
            r4 = 0
            r7 = r10
            r10 = r9
            r9 = r7
            r7 = r4
            r4 = r2
            r2 = r7
        L50:
            if (r2 >= r9) goto L6e
            r5 = r4[r2]
            z2.h r5 = (z2.h) r5
            z2.c r6 = new z2.c
            r6.<init>()
            r0.f91342a = r10
            r0.f91343b = r4
            r0.f91344c = r2
            r0.f91345d = r9
            r0.f91348g = r3
            java.lang.Object r5 = r5.b.a(r5, r6, r0)
            if (r5 != r1) goto L6c
            return r1
        L6c:
            int r2 = r2 + r3
            goto L50
        L6e:
            l30.j0 r9 = l30.j0.f45804a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.d.a(u4.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b4.c<h> e() {
        return this.nodes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u4.g d(u4.g gVar) {
        return gVar;
    }
}
