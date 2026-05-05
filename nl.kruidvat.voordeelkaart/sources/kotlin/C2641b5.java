package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import kotlin.C2634a5;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.p;

/* JADX INFO: renamed from: p3.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Strings.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lp3/a5;", "string", "", "a", "(ILz3/q;I)Ljava/lang/String;", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2641b5 {
    public static final String a(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(-726638443, i12, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
        }
        interfaceC3901q.Q(AndroidCompositionLocals_androidKt.c());
        Resources resources = ((Context) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.d())).getResources();
        C2634a5.Companion companion = C2634a5.INSTANCE;
        String string = C2634a5.j(i11, companion.e()) ? resources.getString(p.f56122i) : C2634a5.j(i11, companion.a()) ? resources.getString(p.f56115b) : C2634a5.j(i11, companion.b()) ? resources.getString(p.f56116c) : C2634a5.j(i11, companion.c()) ? resources.getString(p.f56117d) : C2634a5.j(i11, companion.d()) ? resources.getString(p.f56119f) : C2634a5.j(i11, companion.g()) ? resources.getString(p.f56125l) : C2634a5.j(i11, companion.f()) ? resources.getString(p.f56124k) : C2634a5.j(i11, companion.h()) ? resources.getString(C2792y2.f60793a) : "";
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return string;
    }
}
