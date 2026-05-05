package mf;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SdkDataProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lmf/d;", "", "", "threeDS2SdkVersion", "a", "(Ljava/lang/String;)Ljava/lang/String;", "components-core_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface d {

    /* JADX INFO: compiled from: SdkDataProvider.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static /* synthetic */ String a(d dVar, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createEncodedSdkData");
            }
            if ((i11 & 1) != 0) {
                str = null;
            }
            return dVar.a(str);
        }
    }

    String a(String threeDS2SdkVersion);
}
