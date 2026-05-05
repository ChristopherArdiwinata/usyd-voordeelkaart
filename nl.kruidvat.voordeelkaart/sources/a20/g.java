package a20;

/* JADX INFO: compiled from: UnixFontDirFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public class g extends e {
    @Override // a20.e
    protected String[] b() {
        return new String[]{System.getProperty("user.home") + "/.fonts", "/usr/local/fonts", "/usr/local/share/fonts", "/usr/share/fonts", "/usr/X11R6/lib/X11/fonts"};
    }
}
