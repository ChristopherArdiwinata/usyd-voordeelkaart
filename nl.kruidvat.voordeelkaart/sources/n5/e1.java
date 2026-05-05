package n5;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import o4.m;

/* JADX INFO: compiled from: NodeChain.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a+\u0010\u000b\u001a\u00020\n\"\b\b\u0000\u0010\u0007*\u00020\u0006*\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lo4/m$b;", "prev", "next", "", "c", "(Lo4/m$b;Lo4/m$b;)I", "Lo4/m$c;", "T", "Ln5/z0;", "node", "Ll30/j0;", "e", "(Ln5/z0;Lo4/m$c;)V", "Lo4/m;", "Lb4/c;", "result", "stack", "d", "(Lo4/m;Lb4/c;Lb4/c;)Lb4/c;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e1 {

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo4/m$b;", "element", "", "a", "(Lo4/m$b;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<m.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b4.c<m.b> f51156b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b4.c<m.b> cVar) {
            super(1);
            this.f51156b = cVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(m.b bVar) {
            this.f51156b.b(bVar);
            return Boolean.TRUE;
        }
    }

    public static final int c(m.b bVar, m.b bVar2) {
        if (kotlin.jvm.internal.s.e(bVar, bVar2)) {
            return 2;
        }
        return o4.d.a(bVar, bVar2) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final b4.c<m.b> d(o4.m mVar, b4.c<m.b> cVar, b4.c<o4.m> cVar2) {
        cVar2.b(mVar);
        a aVar = null;
        while (cVar2.getSize() != 0) {
            o4.m mVarR = cVar2.r(cVar2.getSize() - 1);
            if (mVarR instanceof o4.h) {
                o4.h hVar = (o4.h) mVarR;
                cVar2.b(hVar.getInner());
                cVar2.b(hVar.getOuter());
            } else if (mVarR instanceof m.b) {
                cVar.b(mVarR);
            } else {
                if (aVar == null) {
                    aVar = new a(cVar);
                }
                mVarR.e(aVar);
                aVar = aVar;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends m.c> void e(z0<T> z0Var, m.c cVar) {
        kotlin.jvm.internal.s.g(cVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
        z0Var.b(cVar);
    }
}
