package nv;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: compiled from: PipelineUtil.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/google/firebase/firestore/a0;", "pipeline", "Lnv/z;", "b", "(Lcom/google/firebase/firestore/a0;)Lnv/z;", "", "", "a", "(Lcom/google/firebase/firestore/a0;)[Ljava/lang/String;", "com.google.firebase-firebase-firestore"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a0 {
    public static final String[] a(com.google.firebase.firestore.a0 pipeline) {
        kotlin.jvm.internal.s.i(pipeline, "pipeline");
        if (b(pipeline) != z.DOCUMENTS) {
            return null;
        }
        vv.b.c(!pipeline.k().isEmpty(), "Pipeline source is Documents but stages are empty.", new Object[0]);
        rv.r rVar = (rv.r) kotlin.collections.u.s0(pipeline.k());
        if (!(rVar instanceof rv.d)) {
            return null;
        }
        pv.t[] documents = ((rv.d) rVar).getDocuments();
        ArrayList arrayList = new ArrayList(documents.length);
        for (pv.t tVar : documents) {
            arrayList.add(tVar.c());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final z b(com.google.firebase.firestore.a0 pipeline) {
        kotlin.jvm.internal.s.i(pipeline, "pipeline");
        vv.b.c(!pipeline.k().isEmpty(), "Pipeline must have at least one stage to determine its source.", new Object[0]);
        rv.r rVar = (rv.r) kotlin.collections.u.s0(pipeline.k());
        return rVar instanceof rv.b ? z.COLLECTION : rVar instanceof rv.a ? z.COLLECTION_GROUP : rVar instanceof rv.d ? z.DOCUMENTS : z.UNKNOWN;
    }
}
