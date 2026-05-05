package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class yc extends cd {
    yc() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.cd
    public final void b() {
        if (!c()) {
            for (int i11 = 0; i11 < d(); i11++) {
                Map.Entry entryE = e(i11);
                if (((sa) ((zc) entryE).a()).g()) {
                    entryE.setValue(Collections.unmodifiableList((List) entryE.getValue()));
                }
            }
            for (Map.Entry entry : f()) {
                if (((sa) entry.getKey()).g()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.b();
    }
}
