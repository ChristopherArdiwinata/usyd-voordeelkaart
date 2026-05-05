package u3;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import n5.u;
import r2.o;
import v4.f0;
import v4.l1;
import v4.u1;

/* JADX INFO: compiled from: Ripple.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b#\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010-\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lu3/b;", "Lu3/k;", "Lu3/f;", "Lr2/k;", "interactionSource", "", "bounded", "Ll6/i;", "radius", "Lv4/u1;", "color", "Lkotlin/Function0;", "Lu3/c;", "rippleAlpha", "<init>", "(Lr2/k;ZFLv4/u1;Lz30/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lu3/e;", "q3", "()Lu3/e;", "Lx4/f;", "Ll30/j0;", "f3", "(Lx4/f;)V", "Lr2/o$b;", "interaction", "Lu4/k;", "size", "", "targetRadius", "e3", "(Lr2/o$b;JF)V", "m3", "(Lr2/o$b;)V", "J2", "()V", "G1", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lu3/e;", "rippleContainer", "Lu3/i;", "value", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lu3/i;", "r3", "(Lu3/i;)V", "rippleHostView", "material-ripple"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b extends k implements f {

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private e rippleContainer;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private i rippleHostView;

    public /* synthetic */ b(r2.k kVar, boolean z11, float f11, u1 u1Var, z30.a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, z11, f11, u1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 p3(b bVar) {
        u.a(bVar);
        return j0.f45804a;
    }

    private final e q3() {
        e eVar = this.rippleContainer;
        if (eVar != null) {
            s.f(eVar);
            return eVar;
        }
        e eVarC = l.c(l.e((View) n5.i.a(this, AndroidCompositionLocals_androidKt.h())));
        this.rippleContainer = eVarC;
        s.f(eVarC);
        return eVarC;
    }

    private final void r3(i iVar) {
        this.rippleHostView = iVar;
        u.a(this);
    }

    @Override // u3.f
    public void G1() {
        r3(null);
    }

    @Override // o4.m.c
    public void J2() {
        e eVar = this.rippleContainer;
        if (eVar != null) {
            eVar.a(this);
        }
    }

    @Override // u3.k
    public void e3(o.b interaction, long size, float targetRadius) {
        i iVarB = q3().b(this);
        iVarB.b(interaction, getBounded(), size, b40.a.e(targetRadius), i3(), h3().invoke().getPressedAlpha(), new z30.a() { // from class: u3.a
            @Override // z30.a
            public final Object invoke() {
                return b.p3(this.f74996a);
            }
        });
        r3(iVarB);
    }

    @Override // u3.k
    public void f3(x4.f fVar) {
        l1 l1VarE = fVar.getDrawContext().e();
        i iVar = this.rippleHostView;
        if (iVar != null) {
            iVar.m73setRipplePropertiesbiQXAtU(getRippleSize(), b40.a.e(getTargetRadius()), i3(), h3().invoke().getPressedAlpha());
            iVar.draw(f0.d(l1VarE));
        }
    }

    @Override // u3.k
    public void m3(o.b interaction) {
        i iVar = this.rippleHostView;
        if (iVar != null) {
            iVar.e();
        }
    }

    private b(r2.k kVar, boolean z11, float f11, u1 u1Var, z30.a<RippleAlpha> aVar) {
        super(kVar, z11, f11, u1Var, aVar, null);
    }
}
