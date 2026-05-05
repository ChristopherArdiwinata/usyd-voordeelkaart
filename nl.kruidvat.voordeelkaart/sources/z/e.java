package z;

import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import f.x;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, Object> f91299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String[] f91300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<Integer> f91301c;

    public e(List<Integer> list) {
        this.f91301c = list;
        b();
    }

    public static String a(Map<String, Object> map, String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            if (map.containsKey(str)) {
                sb2.append((String) map.get(str));
            } else {
                OTLogger.a(6, "GPPHeader", "encodeToBitString: field not found " + str);
            }
        }
        return sb2.toString();
    }

    public final void b() {
        HashMap map = new HashMap();
        this.f91299a = map;
        map.put("Id", f.a(3, 6));
        this.f91299a.put("Version", f.a(1, 6));
        Map<String, Object> map2 = this.f91299a;
        List<Integer> list = this.f91301c;
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < list.size()) {
            int i12 = i11;
            while (i12 < list.size() - 1) {
                int i13 = i12 + 1;
                if (list.get(i12).intValue() + 1 == list.get(i13).intValue()) {
                    i12 = i13;
                }
            }
            int i14 = i12 + 1;
            arrayList.add(list.subList(i11, i14));
            i11 = i14;
        }
        String strA = f.a(arrayList.size(), 12);
        int iIntValue = 0;
        for (int i15 = 0; i15 < arrayList.size(); i15++) {
            if (((List) arrayList.get(i15)).size() == 1) {
                int iIntValue2 = ((Integer) ((List) arrayList.get(i15)).get(0)).intValue() - iIntValue;
                iIntValue = ((Integer) ((List) arrayList.get(i15)).get(0)).intValue();
                strA = strA + com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 + x.d(iIntValue2);
            } else {
                int iIntValue3 = ((Integer) ((List) arrayList.get(i15)).get(0)).intValue() - iIntValue;
                int iIntValue4 = ((Integer) ((List) arrayList.get(i15)).get(((List) arrayList.get(i15)).size() - 1)).intValue() - ((Integer) ((List) arrayList.get(i15)).get(0)).intValue();
                iIntValue = ((Integer) ((List) arrayList.get(i15)).get(((List) arrayList.get(i15)).size() - 1)).intValue();
                strA = strA + "1" + x.d(iIntValue3) + x.d(iIntValue4);
            }
        }
        map2.put("SectionIds", strA);
        this.f91300b = new String[]{"Id", "Version", "SectionIds"};
    }
}
