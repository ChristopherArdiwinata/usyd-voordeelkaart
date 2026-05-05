package a;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f55a = 3992;

    public static ArrayList<View> a(View view) {
        int i11;
        if (!(view instanceof ViewGroup)) {
            ArrayList<View> arrayList = new ArrayList<>();
            arrayList.add(view);
            return arrayList;
        }
        ArrayList<View> arrayList2 = new ArrayList<>();
        ViewGroup viewGroup = (ViewGroup) view;
        arrayList2.add(view);
        int i12 = 0;
        while (i12 < viewGroup.getChildCount()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(a(viewGroup.getChildAt(i12)));
            arrayList2.addAll(arrayList3);
            i12++;
            if (f55a <= 3991) {
                do {
                    i11 = f55a;
                } while (i11 + 39 != 30);
                while (true) {
                    f55a = ((f55a ^ 4091) + i11) ^ 2562;
                }
            }
        }
        return arrayList2;
    }
}
