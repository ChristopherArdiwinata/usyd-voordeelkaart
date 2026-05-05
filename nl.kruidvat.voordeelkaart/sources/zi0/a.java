package zi0;

import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.regex.Pattern;
import org.jsoup.select.Selector;
import org.jsoup.select.d;

/* JADX INFO: compiled from: DataUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f93429a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f93430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f93431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final char[] f93432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f93433e;

    static {
        Charset charsetForName = Charset.forName(Constants.ENCODING);
        f93430b = charsetForName;
        f93431c = charsetForName.name();
        f93432d = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        f93433e = Selector.a("meta[http-equiv=content-type], meta[charset]");
    }
}
