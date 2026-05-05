package a20;

/* JADX INFO: compiled from: MacFontDirFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends e {
    @Override // a20.e
    protected String[] b() {
        return new String[]{System.getProperty("user.home") + "/Library/Fonts/", "/Library/Fonts/", "/System/Library/Fonts/", "/Network/Library/Fonts/"};
    }
}
