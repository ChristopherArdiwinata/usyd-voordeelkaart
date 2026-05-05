package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import l6.d;

/* JADX INFO: renamed from: l5.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ)\u0010\f\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ)\u0010\r\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ)\u0010\u0013\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, d2 = {"Ll5/v0;", "", "Ll5/w;", "", "Ll5/v;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "Ll5/x0;", "Ll5/u0;", "Ll6/c;", "constraints", "Ll5/w0;", "measure", "(Ll5/x0;Ljava/util/List;Ll6/c;)Ll5/w0;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2455v0 {
    default int a(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C2422n(list.get(i12), EnumC2460x.Min, EnumC2463y.Width));
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, 0, 0, i11, 7, null)).getF46169a();
    }

    default int d(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C2422n(list.get(i12), EnumC2460x.Max, EnumC2463y.Width));
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, 0, 0, i11, 7, null)).getF46169a();
    }

    InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11);

    default int i(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C2422n(list.get(i12), EnumC2460x.Min, EnumC2463y.Height));
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, i11, 0, 0, 13, null)).getF46170b();
    }

    default int j(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.add(new C2422n(list.get(i12), EnumC2460x.Max, EnumC2463y.Height));
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, i11, 0, 0, 13, null)).getF46170b();
    }
}
