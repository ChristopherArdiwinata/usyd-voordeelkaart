package m50;

import m50.v;

/* JADX INFO: compiled from: KotlinClassFinder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w {
    public static final x a(v vVar, k50.g javaClass, q50.c metadataVersion) {
        kotlin.jvm.internal.s.i(vVar, "<this>");
        kotlin.jvm.internal.s.i(javaClass, "javaClass");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        v.a aVarB = vVar.b(javaClass, metadataVersion);
        if (aVarB != null) {
            return aVarB.a();
        }
        return null;
    }

    public static final x b(v vVar, t50.b classId, q50.c metadataVersion) {
        kotlin.jvm.internal.s.i(vVar, "<this>");
        kotlin.jvm.internal.s.i(classId, "classId");
        kotlin.jvm.internal.s.i(metadataVersion, "metadataVersion");
        v.a aVarA = vVar.a(classId, metadataVersion);
        if (aVarA != null) {
            return aVarA.a();
        }
        return null;
    }
}
