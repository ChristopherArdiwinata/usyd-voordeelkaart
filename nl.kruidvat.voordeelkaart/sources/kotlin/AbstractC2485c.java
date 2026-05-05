package kotlin;

import androidx.constraintlayout.core.parser.d;
import com.adyen.threeds2.R;
import kotlin.AbstractC2495i;
import kotlin.Metadata;
import s6.a;
import s6.b;
import s6.c;

/* JADX INFO: renamed from: o6.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstraintScopeCommon.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, d2 = {"Lo6/c;", "Lo6/e0;", "Landroidx/constraintlayout/core/parser/d;", "containerObject", "", "index", "<init>", "(Landroidx/constraintlayout/core/parser/d;I)V", "Lo6/i$c;", "anchor", "Ll6/i;", "margin", "goneMargin", "Ll30/j0;", "b", "(Lo6/i$c;FF)V", "a", "Landroidx/constraintlayout/core/parser/d;", "", "Ljava/lang/String;", "anchorName", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2485c implements InterfaceC2490e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d containerObject;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String anchorName;

    public AbstractC2485c(d dVar, int i11) {
        this.containerObject = dVar;
        this.anchorName = C2481a.f56687a.b(i11);
    }

    @Override // kotlin.InterfaceC2490e0
    public final void b(AbstractC2495i.VerticalAnchor anchor, float margin, float goneMargin) {
        String strB = C2481a.f56687a.b(anchor.getIndex());
        a aVar = new a(new char[0]);
        aVar.p(c.p(anchor.getId().toString()));
        aVar.p(c.p(strB));
        aVar.p(new b(margin));
        aVar.p(new b(goneMargin));
        this.containerObject.O(this.anchorName, aVar);
    }
}
