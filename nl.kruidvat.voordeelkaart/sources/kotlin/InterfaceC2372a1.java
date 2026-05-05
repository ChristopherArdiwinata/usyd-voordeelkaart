package kotlin;

import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import l6.d;

/* JADX INFO: renamed from: l5.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiContentMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bç\u0080\u0001\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b*\u00020\u00022\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0012\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u0013\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J/\u0010\u0014\u001a\u00020\r*\u00020\u000b2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00032\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Ll5/a1;", "", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "Ll5/w0;", "f", "(Ll5/x0;Ljava/util/List;J)Ll5/w0;", "Ll5/w;", "Ll5/v;", "", OTUXParamsKeys.OT_UX_HEIGHT, "a", "(Ll5/w;Ljava/util/List;I)I", OTUXParamsKeys.OT_UX_WIDTH, "i", "d", "j", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2372a1 {
    default int a(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            List<? extends InterfaceC2454v> list2 = list.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C2422n(list2.get(i13), EnumC2460x.Min, EnumC2463y.Width));
            }
            arrayList.add(arrayList2);
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, 0, 0, i11, 7, null)).getF46169a();
    }

    default int d(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            List<? extends InterfaceC2454v> list2 = list.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C2422n(list2.get(i13), EnumC2460x.Max, EnumC2463y.Width));
            }
            arrayList.add(arrayList2);
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, 0, 0, i11, 7, null)).getF46169a();
    }

    InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List<? extends List<? extends InterfaceC2451u0>> list, long j11);

    default int i(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            List<? extends InterfaceC2454v> list2 = list.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C2422n(list2.get(i13), EnumC2460x.Min, EnumC2463y.Height));
            }
            arrayList.add(arrayList2);
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, i11, 0, 0, 13, null)).getF46170b();
    }

    default int j(InterfaceC2457w interfaceC2457w, List<? extends List<? extends InterfaceC2454v>> list, int i11) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            List<? extends InterfaceC2454v> list2 = list.get(i12);
            ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i13 = 0; i13 < size2; i13++) {
                arrayList2.add(new C2422n(list2.get(i13), EnumC2460x.Max, EnumC2463y.Height));
            }
            arrayList.add(arrayList2);
        }
        return f(new C2466z(interfaceC2457w, interfaceC2457w.getLayoutDirection()), arrayList, d.b(0, i11, 0, 0, 13, null)).getF46170b();
    }
}
