package fa;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SQLiteConnection.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lfa/b;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "sql", "Lfa/d;", "P1", "(Ljava/lang/String;)Lfa/d;", "Ll30/j0;", "close", "()V", "sqlite_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface b extends AutoCloseable {
    d P1(String sql);

    @Override // java.lang.AutoCloseable
    void close();
}
