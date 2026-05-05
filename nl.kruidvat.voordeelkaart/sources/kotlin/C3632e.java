package kotlin;

import com.adyen.threeds2.R;
import f70.x;
import f70.z;
import kotlin.C2404i1;
import kotlin.C3632e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n5.j;
import n5.z0;
import o4.m;
import q30.b;
import v5.e;
import z30.l;

/* JADX INFO: renamed from: x2.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000b\u001a\u00020\u00052\n\u0010\n\u001a\u00060\u0002R\u00020\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0018\u00010\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lx2/e;", "Ln5/z0;", "Lx2/e$a;", "<init>", "()V", "Ll30/j0;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "()Lx2/e$a;", "node", "q", "(Lx2/e$a;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx2/e$a;", "attachedNode", "Lf70/x;", "e", "Lf70/x;", "lock", "a", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3632e extends z0<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a attachedNode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private x<j0> lock;

    /* JADX INFO: renamed from: x2.e$a */
    /* JADX INFO: compiled from: AwaitFirstLayoutModifier.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\u0006R\u0018\u0010\f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lx2/e$a;", "Lo4/m$c;", "<init>", "(Lx2/e;)V", "Ll30/j0;", "I2", "()V", "a3", "J2", "Ln5/j$a;", "p", "Ln5/j$a;", "handle", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class a extends m.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private j.a handle;

        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 b3(a aVar, C3632e c3632e, e eVar) {
            j.a aVar2 = aVar.handle;
            if (aVar2 != null) {
                aVar2.a();
            }
            aVar.handle = null;
            x xVar = c3632e.lock;
            if (xVar != null) {
                xVar.v0(j0.f45804a);
            }
            c3632e.lock = null;
            return j0.f45804a;
        }

        @Override // o4.m.c
        public void I2() {
            C3632e.this.attachedNode = this;
            if (C3632e.this.lock != null) {
                a3();
            }
        }

        @Override // o4.m.c
        public void J2() {
            if (C3632e.this.attachedNode == this) {
                C3632e.this.attachedNode = null;
            }
            j.a aVar = this.handle;
            if (aVar != null) {
                aVar.a();
            }
            this.handle = null;
        }

        public final void a3() {
            final C3632e c3632e = C3632e.this;
            this.handle = C2404i1.a(this, 0L, 0L, new l() { // from class: x2.d
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3632e.a.b3(this.f85343a, c3632e, (e) obj);
                }
            });
        }
    }

    public boolean equals(Object other) {
        return other == this;
    }

    public int hashCode() {
        return 234;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a a() {
        return new a();
    }

    public final Object w(Continuation<? super j0> continuation) {
        x<j0> xVarB = this.lock;
        if (xVarB == null) {
            xVarB = z.b(null, 1, null);
            this.lock = xVarB;
            a aVar = this.attachedNode;
            if (aVar != null && aVar.getIsAttached()) {
                aVar.a3();
            }
        }
        Object objA0 = xVarB.a0(continuation);
        return objA0 == b.f() ? objA0 : j0.f45804a;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void b(a node) {
    }
}
