package o4;

import androidx.compose.ui.platform.a2;
import androidx.compose.ui.platform.y1;
import com.adyen.threeds2.R;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.u0;
import l30.j0;
import o4.m;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lo4/m;", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/a2;", "Ll30/j0;", "inspectorInfo", "factory", "b", "(Lo4/m;Lz30/l;Lz30/q;)Lo4/m;", "Lz3/q;", "modifier", "e", "(Lz3/q;Lo4/m;)Lo4/m;", "d", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k {

    /* JADX INFO: compiled from: ComposedModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo4/m$b;", "it", "", "a", "(Lo4/m$b;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.l<m.b, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f56063b = new a();

        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(m.b bVar) {
            return Boolean.valueOf(!(bVar instanceof j));
        }
    }

    /* JADX INFO: compiled from: ComposedModifier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo4/m;", "acc", "Lo4/m$b;", "element", "a", "(Lo4/m;Lo4/m$b;)Lo4/m;"}, k = 3, mv = {2, 0, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.p<m, m.b, m> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3901q f56064b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3901q interfaceC3901q) {
            super(2);
            this.f56064b = interfaceC3901q;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m invoke(m mVar, m.b bVar) {
            boolean z11 = bVar instanceof j;
            m mVarD = bVar;
            if (z11) {
                z30.q<m, InterfaceC3901q, Integer, m> qVarA = ((j) bVar).a();
                kotlin.jvm.internal.s.g(qVarA, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                mVarD = k.d(this.f56064b, (m) ((z30.q) u0.f(qVarA, 3)).invoke(m.INSTANCE, this.f56064b, 0));
            }
            return mVar.x(mVarD);
        }
    }

    public static final m b(m mVar, z30.l<? super a2, j0> lVar, z30.q<? super m, ? super InterfaceC3901q, ? super Integer, ? extends m> qVar) {
        return mVar.x(new j(lVar, qVar));
    }

    public static /* synthetic */ m c(m mVar, z30.l lVar, z30.q qVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lVar = y1.a();
        }
        return b(mVar, lVar, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m d(InterfaceC3901q interfaceC3901q, m mVar) {
        if (mVar.e(a.f56063b)) {
            return mVar;
        }
        interfaceC3901q.D(1219399079);
        m mVar2 = (m) mVar.f(m.INSTANCE, new b(interfaceC3901q));
        interfaceC3901q.W();
        return mVar2;
    }

    public static final m e(InterfaceC3901q interfaceC3901q, m mVar) {
        interfaceC3901q.Y(439770924);
        m mVarD = d(interfaceC3901q, mVar);
        interfaceC3901q.R();
        return mVarD;
    }
}
