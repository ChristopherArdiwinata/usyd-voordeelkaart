package p4;

import android.util.Log;
import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidAutofill.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lp4/c;", "Landroid/view/ViewStructure;", "root", "Ll30/j0;", "b", "(Lp4/c;Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "a", "(Lp4/c;Landroid/util/SparseArray;)V", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h {
    public static final void a(c cVar, SparseArray<AutofillValue> sparseArray) {
        if (cVar.getAutofillTree().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            AutofillValue autofillValueA = d.a(sparseArray.get(iKeyAt));
            m mVar = m.f60850a;
            if (mVar.f(autofillValueA)) {
                cVar.getAutofillTree().b(iKeyAt, mVar.C(autofillValueA).toString());
            } else {
                if (mVar.d(autofillValueA)) {
                    throw new l30.r("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (mVar.e(autofillValueA)) {
                    throw new l30.r("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (mVar.g(autofillValueA)) {
                    throw new l30.r("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(c cVar, ViewStructure viewStructure) {
        if (cVar.getAutofillTree().a().isEmpty()) {
            return;
        }
        int iA = m.f60850a.a(viewStructure, cVar.getAutofillTree().a().size());
        for (Map.Entry<Integer, s> entry : cVar.getAutofillTree().a().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            s value = entry.getValue();
            m mVar = m.f60850a;
            ViewStructure viewStructureH = mVar.h(viewStructure, iA);
            mVar.j(viewStructureH, cVar.getRootAutofillId(), iIntValue);
            mVar.w(viewStructureH, iIntValue, cVar.getView().getContext().getPackageName(), null, null);
            mVar.k(viewStructureH, w.b(v.INSTANCE.a()));
            List<u> listA = value.a();
            ArrayList arrayList = new ArrayList(listA.size());
            int size = listA.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(g.a(listA.get(i11)));
            }
            mVar.i(viewStructureH, (String[]) arrayList.toArray(new String[0]));
            u4.g boundingBox = value.getBoundingBox();
            if (boundingBox == null) {
                Log.w("Autofill Warning", "Bounding box not set.\n                        Did you call perform autofillTree before the component was positioned? ");
            } else {
                int iRound = Math.round(boundingBox.getLeft());
                int iRound2 = Math.round(boundingBox.getTop());
                int iRound3 = Math.round(boundingBox.getRight());
                m.f60850a.s(viewStructureH, iRound, iRound2, 0, 0, iRound3 - iRound, Math.round(boundingBox.getBottom()) - iRound2);
            }
            iA++;
        }
    }
}
