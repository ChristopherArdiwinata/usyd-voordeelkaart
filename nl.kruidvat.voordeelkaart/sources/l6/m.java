package l6;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: FontScaling.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Ll6/m;", "", "Ll6/i;", "Ll6/w;", "a0", "(F)J", "g0", "(J)F", "", "N1", "()F", "getFontScale$annotations", "()V", "fontScale", "ui-unit"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface m {
    /* JADX INFO: renamed from: N1 */
    float getFontScale();

    default long a0(float f11) {
        m6.b bVar = m6.b.f49452a;
        if (!bVar.f(getFontScale())) {
            return x.f(f11 / getFontScale());
        }
        m6.a aVarB = bVar.b(getFontScale());
        return x.f(aVarB != null ? aVarB.a(f11) : f11 / getFontScale());
    }

    default float g0(long j11) {
        if (!y.g(w.g(j11), y.INSTANCE.b())) {
            n.b("Only Sp can convert to Px");
        }
        m6.b bVar = m6.b.f49452a;
        if (!bVar.f(getFontScale())) {
            return i.j(w.h(j11) * getFontScale());
        }
        m6.a aVarB = bVar.b(getFontScale());
        float fH = w.h(j11);
        return aVarB == null ? i.j(fH * getFontScale()) : i.j(aVarB.b(fH));
    }
}
