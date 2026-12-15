.class public Lcom/native/client/XAPKManager;
.super Ljava/lang/Object;
.source "XAPKManager.java"


# static fields
.field private static ASSET_CONTAINER_FILENAME:Ljava/lang/String;

.field private static BUFFER_SIZE:I

.field private static FINGERPRINT_FILENAME:Ljava/lang/String;

.field private static TAG:Ljava/lang/String;

.field private static mCachedAssetPath:Ljava/lang/String;

.field private static final mLock:Ljava/util/concurrent/locks/Lock;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 23
    const-string v0, "native.xapkmanager"

    sput-object v0, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    .line 25
    const-string v0, "main.1.com.native.client.obb"

    sput-object v0, Lcom/native/client/XAPKManager;->ASSET_CONTAINER_FILENAME:Ljava/lang/String;

    .line 26
    const-string v0, "fingerprint.txt"

    sput-object v0, Lcom/native/client/XAPKManager;->FINGERPRINT_FILENAME:Ljava/lang/String;

    .line 27
    const/16 v0, 0x2000

    sput v0, Lcom/native/client/XAPKManager;->BUFFER_SIZE:I

    .line 29
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    sput-object v0, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    .line 30
    const/4 v0, 0x0

    sput-object v0, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static clearDirectory(Ljava/io/File;)Z
    .locals 7
    .param p0, "directory"    # Ljava/io/File;

    .prologue
    const/4 v2, 0x1

    const/4 v3, 0x0

    .line 225
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v4

    if-nez v4, :cond_1

    .line 226
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    move-result v3

    .line 243
    :cond_0
    :goto_0
    return v3

    .line 227
    :cond_1
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-nez v4, :cond_3

    .line 228
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    move-result v4

    if-eqz v4, :cond_2

    :goto_1
    move v3, v2

    goto :goto_0

    :cond_2
    move v2, v3

    goto :goto_1

    .line 230
    :cond_3
    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v1

    .line 231
    .local v1, "children":[Ljava/io/File;
    if-eqz v1, :cond_0

    .line 233
    array-length v5, v1

    move v4, v3

    :goto_2
    if-ge v4, v5, :cond_6

    aget-object v0, v1, v4

    .line 235
    .local v0, "child":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 237
    invoke-static {v0}, Lcom/native/client/XAPKManager;->clearDirectory(Ljava/io/File;)Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    move-result v6

    if-eqz v6, :cond_0

    .line 233
    :cond_4
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 240
    :cond_5
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    move-result v6

    if-nez v6, :cond_4

    goto :goto_0

    .end local v0    # "child":Ljava/io/File;
    :cond_6
    move v3, v2

    .line 243
    goto :goto_0
.end method

.method private static hasValidAssetTree(Ljava/io/File;)Z
    .locals 8
    .param p0, "baseAssetPath"    # Ljava/io/File;

    .prologue
    const-wide/16 v6, 0x0

    .line 215
    new-instance v1, Ljava/io/File;

    const-string v4, "content"

    invoke-direct {v1, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 216
    .local v1, "contentPath":Ljava/io/File;
    new-instance v0, Ljava/io/File;

    const-string v4, "fonts/Arial.font"

    invoke-direct {v0, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 217
    .local v0, "arialFont":Ljava/io/File;
    new-instance v3, Ljava/io/File;

    const-string v4, "textures"

    invoke-direct {v3, v1, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 218
    .local v3, "texturesPath":Ljava/io/File;
    new-instance v2, Ljava/io/File;

    const-string v4, "shaders/shaders_glsles.pack"

    invoke-direct {v2, p0, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 219
    .local v2, "glslEsShaderPack":Ljava/io/File;
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v4

    cmp-long v4, v4, v6

    if-lez v4, :cond_0

    .line 220
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v2}, Ljava/io/File;->length()J

    move-result-wide v4

    cmp-long v4, v4, v6

    if-lez v4, :cond_0

    const/4 v4, 0x1

    .line 219
    :goto_0
    return v4

    .line 220
    :cond_0
    const/4 v4, 0x0

    goto :goto_0
.end method

.method private static readAssetsFingerprint(Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .param p0, "baseAssetPath"    # Ljava/lang/String;

    .prologue
    .line 186
    const-string v1, ""

    .line 187
    .local v1, "fingerprint":Ljava/lang/String;
    new-instance v0, Ljava/io/File;

    sget-object v4, Lcom/native/client/XAPKManager;->FINGERPRINT_FILENAME:Ljava/lang/String;

    invoke-direct {v0, p0, v4}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 189
    .local v0, "file":Ljava/io/File;
    const/4 v2, 0x0

    .line 192
    .local v2, "reader":Ljava/io/BufferedReader;
    :try_start_0
    new-instance v3, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/FileReader;

    invoke-direct {v4, v0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 193
    .end local v2    # "reader":Ljava/io/BufferedReader;
    .local v3, "reader":Ljava/io/BufferedReader;
    :try_start_1
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move-result-object v1

    .line 202
    if-eqz v3, :cond_0

    .line 203
    :try_start_2
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :cond_0
    move-object v2, v3

    .line 210
    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v2    # "reader":Ljava/io/BufferedReader;
    :cond_1
    :goto_0
    return-object v1

    .line 205
    .end local v2    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    :catch_0
    move-exception v4

    move-object v2, v3

    .line 208
    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v2    # "reader":Ljava/io/BufferedReader;
    goto :goto_0

    .line 195
    :catch_1
    move-exception v4

    .line 202
    :goto_1
    if-eqz v2, :cond_1

    .line 203
    :try_start_3
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_0

    .line 205
    :catch_2
    move-exception v4

    goto :goto_0

    .line 200
    :catchall_0
    move-exception v4

    .line 202
    :goto_2
    if-eqz v2, :cond_2

    .line 203
    :try_start_4
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 208
    :cond_2
    :goto_3
    throw v4

    .line 205
    :catch_3
    move-exception v5

    goto :goto_3

    .line 200
    .end local v2    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    :catchall_1
    move-exception v4

    move-object v2, v3

    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v2    # "reader":Ljava/io/BufferedReader;
    goto :goto_2

    .line 195
    .end local v2    # "reader":Ljava/io/BufferedReader;
    .restart local v3    # "reader":Ljava/io/BufferedReader;
    :catch_4
    move-exception v4

    move-object v2, v3

    .end local v3    # "reader":Ljava/io/BufferedReader;
    .restart local v2    # "reader":Ljava/io/BufferedReader;
    goto :goto_1
.end method

.method private static readOBBFingerprint(Landroid/content/Context;)Ljava/lang/String;
    .locals 8
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 146
    const/4 v3, 0x0

    .line 148
    .local v3, "fingerprint":Ljava/lang/String;
    const/4 v4, 0x0

    .line 149
    .local v4, "inputStream":Ljava/io/InputStream;
    const/4 v0, 0x0

    .line 152
    .local v0, "bufferReader":Ljava/io/BufferedReader;
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v5

    sget-object v6, Lcom/native/client/XAPKManager;->FINGERPRINT_FILENAME:Ljava/lang/String;

    invoke-virtual {v5, v6}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v4

    .line 153
    new-instance v1, Ljava/io/BufferedReader;

    new-instance v5, Ljava/io/InputStreamReader;

    invoke-direct {v5, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v1, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 154
    .end local v0    # "bufferReader":Ljava/io/BufferedReader;
    .local v1, "bufferReader":Ljava/io/BufferedReader;
    :try_start_1
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v3

    .line 155
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V

    .line 156
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 167
    if-eqz v1, :cond_0

    .line 168
    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V

    .line 170
    :cond_0
    if-eqz v4, :cond_1

    .line 171
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_4

    .line 177
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 178
    .end local v1    # "bufferReader":Ljava/io/BufferedReader;
    .restart local v0    # "bufferReader":Ljava/io/BufferedReader;
    const/4 v4, 0x0

    .line 181
    :goto_1
    return-object v3

    .line 158
    :catch_0
    move-exception v2

    .line 160
    .local v2, "e":Ljava/io/IOException;
    :goto_2
    :try_start_3
    sget-object v5, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Exception: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 161
    const-string v5, "OBB_FINGERPRINT_READ_FAILED"

    invoke-static {v5, v2}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 167
    if-eqz v0, :cond_2

    .line 168
    :try_start_4
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V

    .line 170
    :cond_2
    if-eqz v4, :cond_3

    .line 171
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    .line 177
    :cond_3
    :goto_3
    const/4 v0, 0x0

    .line 178
    const/4 v4, 0x0

    .line 179
    goto :goto_1

    .line 165
    .end local v2    # "e":Ljava/io/IOException;
    :catchall_0
    move-exception v5

    .line 167
    :goto_4
    if-eqz v0, :cond_4

    .line 168
    :try_start_5
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V

    .line 170
    :cond_4
    if-eqz v4, :cond_5

    .line 171
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 177
    :cond_5
    :goto_5
    const/4 v0, 0x0

    .line 178
    const/4 v4, 0x0

    .line 179
    throw v5

    .line 173
    :catch_1
    move-exception v6

    goto :goto_5

    .line 165
    .end local v0    # "bufferReader":Ljava/io/BufferedReader;
    .restart local v1    # "bufferReader":Ljava/io/BufferedReader;
    :catchall_1
    move-exception v5

    move-object v0, v1

    .end local v1    # "bufferReader":Ljava/io/BufferedReader;
    .restart local v0    # "bufferReader":Ljava/io/BufferedReader;
    goto :goto_4

    .line 173
    .restart local v2    # "e":Ljava/io/IOException;
    :catch_2
    move-exception v5

    goto :goto_3

    .line 158
    .end local v0    # "bufferReader":Ljava/io/BufferedReader;
    .end local v2    # "e":Ljava/io/IOException;
    .restart local v1    # "bufferReader":Ljava/io/BufferedReader;
    :catch_3
    move-exception v2

    move-object v0, v1

    .end local v1    # "bufferReader":Ljava/io/BufferedReader;
    .restart local v0    # "bufferReader":Ljava/io/BufferedReader;
    goto :goto_2

    .line 173
    .end local v0    # "bufferReader":Ljava/io/BufferedReader;
    .restart local v1    # "bufferReader":Ljava/io/BufferedReader;
    :catch_4
    move-exception v5

    goto :goto_0
.end method

.method public static unpackAssets(Landroid/content/Context;)Ljava/lang/String;
    .locals 11
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    const/4 v1, 0x1

    const/4 v7, 0x0

    const/4 v6, 0x0

    .line 61
    sget-object v8, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v8}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 64
    :try_start_0
    sget-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    if-eqz v8, :cond_0

    new-instance v8, Ljava/io/File;

    sget-object v9, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-direct {v8, v9}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Ljava/io/File;->isDirectory()Z

    move-result v8

    if-eqz v8, :cond_0

    .line 66
    const-string v6, "OBB"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u0627\u0633\u062a\u062e\u062f\u0627\u0645 \u0645\u0633\u0627\u0631 \u0627\u0644\u0623\u0635\u0648\u0644 \u0627\u0644\u0645\u062d\u0641\u0648\u0638 \u0641\u064a \u0627\u0644\u0630\u0627\u0643\u0631\u0629: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    sget-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    sget-object v6, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 136
    :goto_0
    return-object v6

    .line 69
    :cond_0
    const/4 v8, 0x0

    :try_start_1
    sput-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    .line 71
    const-string v8, "assets"

    const/4 v9, 0x0

    invoke-virtual {p0, v8, v9}, Landroid/content/Context;->getDir(Ljava/lang/String;I)Ljava/io/File;

    move-result-object v2

    .line 72
    .local v2, "baseAssetPath":Ljava/io/File;
    const-string v8, "OBB"

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u0645\u0633\u0627\u0631 \u0627\u0644\u0623\u0635\u0648\u0644 \u0627\u0644\u062e\u0627\u0635="

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    const-string v10, ", exists="

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    .line 73
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    move-result v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 72
    invoke-static {v8, v9}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 74
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    move-result v8

    if-nez v8, :cond_1

    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    move-result v8

    if-nez v8, :cond_1

    .line 76
    sget-object v7, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "Unable to create private asset directory: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    const-string v7, "OBB"

    const-string v8, "\u062a\u0639\u0630\u0651\u0631 \u0625\u0646\u0634\u0627\u0621 \u0645\u062c\u0644\u062f \u0627\u0644\u0623\u0635\u0648\u0644 \u0627\u0644\u062e\u0627\u0635."

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto :goto_0

    .line 81
    :cond_1
    :try_start_2
    invoke-static {p0}, Lcom/native/client/XAPKManager;->readOBBFingerprint(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 82
    .local v3, "obbFingerprint":Ljava/lang/String;
    const-string v9, "OBB"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "\u0642\u0631\u0627\u0621\u0629 \u0628\u0635\u0645\u0629 OBB \u0627\u0644\u0645\u0636\u0645\u0651\u0646: present="

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    if-eqz v3, :cond_3

    .line 83
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_3

    move v8, v1

    :goto_1
    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 82
    invoke-static {v9, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_4

    .line 86
    :cond_2
    sget-object v7, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v8, "Packaged OBB fingerprint is missing or empty"

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_0

    :cond_3
    move v8, v7

    .line 83
    goto :goto_1

    .line 90
    :cond_4
    :try_start_3
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lcom/native/client/XAPKManager;->readAssetsFingerprint(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 91
    .local v0, "assetsFingerprint":Ljava/lang/String;
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_5

    invoke-static {v2}, Lcom/native/client/XAPKManager;->hasValidAssetTree(Ljava/io/File;)Z

    move-result v8

    if-eqz v8, :cond_5

    .line 92
    .local v1, "assetsReady":Z
    :goto_2
    const-string v7, "OBB"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "cacheFingerprintMatches="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 93
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", requiredAssetsValid="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    .line 94
    invoke-static {v2}, Lcom/native/client/XAPKManager;->hasValidAssetTree(Ljava/io/File;)Z

    move-result v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", reuseCache="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 92
    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 95
    if-nez v1, :cond_a

    .line 97
    const-string v7, "OBB"

    const-string v8, "\u0633\u064a\u064f\u0639\u0627\u062f \u0641\u0643 OBB \u0644\u0623\u0646 \u0627\u0644\u0628\u0635\u0645\u0629 \u0623\u0648 \u0645\u0644\u0641\u0627\u062a \u0627\u0644\u0645\u062d\u0631\u0643 \u0627\u0644\u0645\u0637\u0644\u0648\u0628\u0629 \u063a\u064a\u0631 \u0645\u0637\u0627\u0628\u0642\u0629."

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 98
    invoke-static {v2}, Lcom/native/client/XAPKManager;->clearDirectory(Ljava/io/File;)Z

    move-result v7

    if-nez v7, :cond_6

    .line 100
    sget-object v7, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v8, "Unable to clear stale extracted assets"

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 101
    const-string v7, "OBB"

    const-string v8, "\u062a\u0639\u0630\u0651\u0631 \u062a\u0646\u0638\u064a\u0641 \u0627\u0644\u0645\u0644\u0641\u0627\u062a \u0627\u0644\u0645\u0633\u062a\u062e\u0631\u062c\u0629 \u0627\u0644\u0642\u062f\u064a\u0645\u0629."

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_0

    .end local v1    # "assetsReady":Z
    :cond_5
    move v1, v7

    .line 91
    goto :goto_2

    .line 105
    .restart local v1    # "assetsReady":Z
    :cond_6
    :try_start_4
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v7}, Lcom/native/client/XAPKManager;->unzipContainer(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v5

    .line 106
    .local v5, "unpacked":Z
    invoke-static {v2}, Lcom/native/client/XAPKManager;->hasValidAssetTree(Ljava/io/File;)Z

    move-result v4

    .line 107
    .local v4, "requiredAssetsValid":Z
    const-string v7, "OBB"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "\u0627\u0646\u062a\u0647\u0649 \u0641\u0643 OBB\u061b unpacked="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    const-string v9, ", requiredAssetsValid="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 109
    if-eqz v5, :cond_7

    if-nez v4, :cond_8

    .line 111
    :cond_7
    sget-object v7, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v8, "OBB extraction failed or required content assets are missing"

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 112
    const-string v7, "OBB"

    const-string v8, "\u0641\u0634\u0644 \u0641\u0643 OBB \u0623\u0648 \u063a\u0627\u0628\u062a \u0645\u0644\u0641\u0627\u062a \u0627\u0644\u0645\u062d\u062a\u0648\u0649 \u0627\u0644\u0623\u0633\u0627\u0633\u064a\u0629."

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 113
    invoke-static {v2}, Lcom/native/client/XAPKManager;->clearDirectory(Ljava/io/File;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_0

    .line 117
    :cond_8
    :try_start_5
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Lcom/native/client/XAPKManager;->writeFingerprint(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_9

    .line 118
    invoke-virtual {v2}, Ljava/io/File;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/native/client/XAPKManager;->readAssetsFingerprint(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_a

    .line 120
    :cond_9
    sget-object v7, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v8, "Unable to persist the extracted OBB fingerprint"

    invoke-static {v7, v8}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 121
    const-string v7, "OBB"

    const-string v8, "\u062a\u0639\u0630\u0651\u0631 \u062d\u0641\u0638 \u0628\u0635\u0645\u0629 OBB \u0628\u0639\u062f \u0641\u0643 \u0627\u0644\u0645\u062d\u062a\u0648\u0649."

    invoke-static {v7, v8}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    invoke-static {v2}, Lcom/native/client/XAPKManager;->clearDirectory(Ljava/io/File;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_0

    .line 127
    .end local v4    # "requiredAssetsValid":Z
    .end local v5    # "unpacked":Z
    :cond_a
    :try_start_6
    new-instance v6, Ljava/io/File;

    const-string v7, "content"

    invoke-direct {v6, v2, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v6

    sput-object v6, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    .line 128
    new-instance v6, Ljava/io/File;

    sget-object v7, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-direct {v6, v7}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/io/File;->isDirectory()Z

    move-result v6

    if-nez v6, :cond_b

    .line 130
    sget-object v6, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Extracted content directory is unavailable: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    sget-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 131
    const-string v6, "OBB"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u0645\u062c\u0644\u062f content \u063a\u064a\u0631 \u0645\u062a\u0627\u062d \u0628\u0639\u062f \u0627\u0644\u0627\u0633\u062a\u062e\u0631\u0627\u062c: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    sget-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V

    .line 132
    const/4 v6, 0x0

    sput-object v6, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    .line 136
    :goto_3
    sget-object v6, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 140
    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_0

    .line 134
    :cond_b
    :try_start_7
    const-string v6, "OBB"

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "\u0627\u0644\u0623\u0635\u0648\u0644 \u062c\u0627\u0647\u0632\u0629 \u0641\u064a "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    sget-object v8, Lcom/native/client/XAPKManager;->mCachedAssetPath:Ljava/lang/String;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_3

    .line 140
    .end local v0    # "assetsFingerprint":Ljava/lang/String;
    .end local v1    # "assetsReady":Z
    .end local v2    # "baseAssetPath":Ljava/io/File;
    .end local v3    # "obbFingerprint":Ljava/lang/String;
    :catchall_0
    move-exception v6

    sget-object v7, Lcom/native/client/XAPKManager;->mLock:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v7}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 141
    throw v6
.end method

.method public static unpackAssetsAsync(Landroid/content/Context;)V
    .locals 2
    .param p0, "context"    # Landroid/content/Context;

    .prologue
    .line 41
    new-instance v0, Lcom/native/client/XAPKManager$1;

    invoke-direct {v0, p0}, Lcom/native/client/XAPKManager$1;-><init>(Landroid/content/Context;)V

    .line 49
    .local v0, "runnable":Ljava/lang/Runnable;
    new-instance v1, Ljava/lang/Thread;

    invoke-direct {v1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 50
    return-void
.end method

.method private static unzipContainer(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 18
    .param p0, "context"    # Landroid/content/Context;
    .param p1, "baseAssetPath"    # Ljava/lang/String;

    .prologue
    .line 248
    sget v15, Lcom/native/client/XAPKManager;->BUFFER_SIZE:I

    new-array v1, v15, [B

    .line 249
    .local v1, "buffer":[B
    const/4 v5, 0x0

    .line 250
    .local v5, "inputStream":Ljava/io/InputStream;
    const/4 v13, 0x0

    .line 253
    .local v13, "zin":Ljava/util/zip/ZipInputStream;
    :try_start_0
    new-instance v15, Ljava/io/File;

    move-object/from16 v0, p1

    invoke-direct {v15, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v15}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    move-result-object v8

    .line 254
    .local v8, "root":Ljava/io/File;
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v16

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    sget-object v16, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual/range {v15 .. v16}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 255
    .local v9, "rootPath":Ljava/lang/String;
    new-instance v6, Ljava/io/BufferedInputStream;

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v15

    sget-object v16, Lcom/native/client/XAPKManager;->ASSET_CONTAINER_FILENAME:Ljava/lang/String;

    invoke-virtual/range {v15 .. v16}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v15

    invoke-direct {v6, v15}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_7
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 256
    .end local v5    # "inputStream":Ljava/io/InputStream;
    .local v6, "inputStream":Ljava/io/InputStream;
    :try_start_1
    new-instance v14, Ljava/util/zip/ZipInputStream;

    invoke-direct {v14, v6}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_8
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 258
    .end local v13    # "zin":Ljava/util/zip/ZipInputStream;
    .local v14, "zin":Ljava/util/zip/ZipInputStream;
    const/4 v3, 0x0

    .line 260
    .local v3, "entries":I
    :goto_0
    :try_start_2
    invoke-virtual {v14}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v12

    .local v12, "ze":Ljava/util/zip/ZipEntry;
    if-eqz v12, :cond_7

    .line 262
    add-int/lit8 v3, v3, 0x1

    .line 263
    new-instance v15, Ljava/io/File;

    invoke-virtual {v12}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-direct {v15, v8, v0}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v15}, Ljava/io/File;->getCanonicalFile()Ljava/io/File;

    move-result-object v11

    .line 264
    .local v11, "unzipFile":Ljava/io/File;
    invoke-virtual {v11}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v15, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v15

    if-nez v15, :cond_1

    .line 265
    new-instance v15, Ljava/io/IOException;

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "Unsafe OBB entry path: "

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual {v12}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v17

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    invoke-direct/range {v15 .. v16}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v15
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 296
    .end local v11    # "unzipFile":Ljava/io/File;
    .end local v12    # "ze":Ljava/util/zip/ZipEntry;
    :catch_0
    move-exception v2

    move-object v13, v14

    .end local v14    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v13    # "zin":Ljava/util/zip/ZipInputStream;
    move-object v5, v6

    .line 298
    .end local v3    # "entries":I
    .end local v6    # "inputStream":Ljava/io/InputStream;
    .end local v8    # "root":Ljava/io/File;
    .end local v9    # "rootPath":Ljava/lang/String;
    .local v2, "e":Ljava/lang/Exception;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    :goto_1
    :try_start_3
    sget-object v15, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v16, "Unzip exception"

    move-object/from16 v0, v16

    invoke-static {v15, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 299
    const-string v15, "OBB_EXTRACTION_FAILED"

    invoke-static {v15, v2}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 300
    const/4 v15, 0x0

    .line 304
    if-eqz v13, :cond_b

    .line 306
    :try_start_4
    invoke-virtual {v13}, Ljava/util/zip/ZipInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_5

    .line 300
    .end local v2    # "e":Ljava/lang/Exception;
    :cond_0
    :goto_2
    return v15

    .line 267
    .end local v5    # "inputStream":Ljava/io/InputStream;
    .end local v13    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v3    # "entries":I
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v8    # "root":Ljava/io/File;
    .restart local v9    # "rootPath":Ljava/lang/String;
    .restart local v11    # "unzipFile":Ljava/io/File;
    .restart local v12    # "ze":Ljava/util/zip/ZipEntry;
    .restart local v14    # "zin":Ljava/util/zip/ZipInputStream;
    :cond_1
    :try_start_5
    invoke-virtual {v12}, Ljava/util/zip/ZipEntry;->isDirectory()Z

    move-result v15

    if-eqz v15, :cond_3

    .line 269
    invoke-virtual {v11}, Ljava/io/File;->isDirectory()Z

    move-result v15

    if-nez v15, :cond_6

    invoke-virtual {v11}, Ljava/io/File;->mkdirs()Z

    move-result v15

    if-nez v15, :cond_6

    .line 270
    new-instance v15, Ljava/io/IOException;

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "Unable to create OBB directory: "

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    invoke-direct/range {v15 .. v16}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v15
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 304
    .end local v11    # "unzipFile":Ljava/io/File;
    .end local v12    # "ze":Ljava/util/zip/ZipEntry;
    :catchall_0
    move-exception v15

    move-object v13, v14

    .end local v14    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v13    # "zin":Ljava/util/zip/ZipInputStream;
    move-object v5, v6

    .end local v3    # "entries":I
    .end local v6    # "inputStream":Ljava/io/InputStream;
    .end local v8    # "root":Ljava/io/File;
    .end local v9    # "rootPath":Ljava/lang/String;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    :goto_3
    if-eqz v13, :cond_c

    .line 306
    :try_start_6
    invoke-virtual {v13}, Ljava/util/zip/ZipInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_6

    .line 312
    :cond_2
    :goto_4
    throw v15

    .line 274
    .end local v5    # "inputStream":Ljava/io/InputStream;
    .end local v13    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v3    # "entries":I
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v8    # "root":Ljava/io/File;
    .restart local v9    # "rootPath":Ljava/lang/String;
    .restart local v11    # "unzipFile":Ljava/io/File;
    .restart local v12    # "ze":Ljava/util/zip/ZipEntry;
    .restart local v14    # "zin":Ljava/util/zip/ZipInputStream;
    :cond_3
    :try_start_7
    invoke-virtual {v11}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v7

    .line 275
    .local v7, "parentDir":Ljava/io/File;
    if-eqz v7, :cond_4

    invoke-virtual {v7}, Ljava/io/File;->isDirectory()Z

    move-result v15

    if-nez v15, :cond_4

    invoke-virtual {v7}, Ljava/io/File;->mkdirs()Z

    move-result v15

    if-nez v15, :cond_4

    .line 276
    new-instance v15, Ljava/io/IOException;

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "Unable to create OBB parent directory: "

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    invoke-direct/range {v15 .. v16}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v15

    .line 278
    :cond_4
    new-instance v4, Ljava/io/BufferedOutputStream;

    new-instance v15, Ljava/io/FileOutputStream;

    const/16 v16, 0x0

    move/from16 v0, v16

    invoke-direct {v15, v11, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;Z)V

    sget v16, Lcom/native/client/XAPKManager;->BUFFER_SIZE:I

    move/from16 v0, v16

    invoke-direct {v4, v15, v0}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;I)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 282
    .local v4, "fout":Ljava/io/BufferedOutputStream;
    :goto_5
    const/4 v15, 0x0

    :try_start_8
    sget v16, Lcom/native/client/XAPKManager;->BUFFER_SIZE:I

    move/from16 v0, v16

    invoke-virtual {v14, v1, v15, v0}, Ljava/util/zip/ZipInputStream;->read([BII)I

    move-result v10

    .local v10, "size":I
    const/4 v15, -0x1

    if-eq v10, v15, :cond_5

    .line 283
    const/4 v15, 0x0

    invoke-virtual {v4, v1, v15, v10}, Ljava/io/BufferedOutputStream;->write([BII)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    goto :goto_5

    .line 287
    .end local v10    # "size":I
    :catchall_1
    move-exception v15

    :try_start_9
    invoke-virtual {v4}, Ljava/io/BufferedOutputStream;->close()V

    .line 288
    throw v15

    .line 287
    .restart local v10    # "size":I
    :cond_5
    invoke-virtual {v4}, Ljava/io/BufferedOutputStream;->close()V

    .line 290
    .end local v4    # "fout":Ljava/io/BufferedOutputStream;
    .end local v7    # "parentDir":Ljava/io/File;
    .end local v10    # "size":I
    :cond_6
    invoke-virtual {v14}, Ljava/util/zip/ZipInputStream;->closeEntry()V

    goto/16 :goto_0

    .line 292
    .end local v11    # "unzipFile":Ljava/io/File;
    :cond_7
    const-string v15, "OBB_EXTRACT"

    new-instance v16, Ljava/lang/StringBuilder;

    invoke-direct/range {v16 .. v16}, Ljava/lang/StringBuilder;-><init>()V

    const-string v17, "\u0627\u0643\u062a\u0645\u0644 \u0641\u0643 \u0645\u0644\u0641 OBB\u061b entries="

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v16

    const-string v17, ", root="

    invoke-virtual/range {v16 .. v17}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    move-object/from16 v0, v16

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v16

    invoke-static/range {v15 .. v16}, Lcom/native/client/StartupDiagnostics;->record(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 294
    if-lez v3, :cond_9

    const/4 v15, 0x1

    .line 304
    :goto_6
    if-eqz v14, :cond_a

    .line 306
    :try_start_a
    invoke-virtual {v14}, Ljava/util/zip/ZipInputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4

    :cond_8
    :goto_7
    move-object v13, v14

    .end local v14    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v13    # "zin":Ljava/util/zip/ZipInputStream;
    move-object v5, v6

    .line 294
    .end local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    goto/16 :goto_2

    .end local v5    # "inputStream":Ljava/io/InputStream;
    .end local v13    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v14    # "zin":Ljava/util/zip/ZipInputStream;
    :cond_9
    const/4 v15, 0x0

    goto :goto_6

    .line 308
    :cond_a
    if-eqz v6, :cond_8

    .line 310
    :try_start_b
    invoke-virtual {v6}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_1

    goto :goto_7

    :catch_1
    move-exception v16

    goto :goto_7

    .line 308
    .end local v3    # "entries":I
    .end local v6    # "inputStream":Ljava/io/InputStream;
    .end local v8    # "root":Ljava/io/File;
    .end local v9    # "rootPath":Ljava/lang/String;
    .end local v12    # "ze":Ljava/util/zip/ZipEntry;
    .end local v14    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v2    # "e":Ljava/lang/Exception;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    .restart local v13    # "zin":Ljava/util/zip/ZipInputStream;
    :cond_b
    if-eqz v5, :cond_0

    .line 310
    :try_start_c
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_2

    goto/16 :goto_2

    :catch_2
    move-exception v16

    goto/16 :goto_2

    .line 308
    .end local v2    # "e":Ljava/lang/Exception;
    :cond_c
    if-eqz v5, :cond_2

    .line 310
    :try_start_d
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_3

    goto/16 :goto_4

    :catch_3
    move-exception v16

    goto/16 :goto_4

    .line 306
    .end local v5    # "inputStream":Ljava/io/InputStream;
    .end local v13    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v3    # "entries":I
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v8    # "root":Ljava/io/File;
    .restart local v9    # "rootPath":Ljava/lang/String;
    .restart local v12    # "ze":Ljava/util/zip/ZipEntry;
    .restart local v14    # "zin":Ljava/util/zip/ZipInputStream;
    :catch_4
    move-exception v16

    goto :goto_7

    .end local v3    # "entries":I
    .end local v6    # "inputStream":Ljava/io/InputStream;
    .end local v8    # "root":Ljava/io/File;
    .end local v9    # "rootPath":Ljava/lang/String;
    .end local v12    # "ze":Ljava/util/zip/ZipEntry;
    .end local v14    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v2    # "e":Ljava/lang/Exception;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    .restart local v13    # "zin":Ljava/util/zip/ZipInputStream;
    :catch_5
    move-exception v16

    goto/16 :goto_2

    .end local v2    # "e":Ljava/lang/Exception;
    :catch_6
    move-exception v16

    goto/16 :goto_4

    .line 304
    :catchall_2
    move-exception v15

    goto/16 :goto_3

    .end local v5    # "inputStream":Ljava/io/InputStream;
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v8    # "root":Ljava/io/File;
    .restart local v9    # "rootPath":Ljava/lang/String;
    :catchall_3
    move-exception v15

    move-object v5, v6

    .end local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    goto/16 :goto_3

    .line 296
    .end local v8    # "root":Ljava/io/File;
    .end local v9    # "rootPath":Ljava/lang/String;
    :catch_7
    move-exception v2

    goto/16 :goto_1

    .end local v5    # "inputStream":Ljava/io/InputStream;
    .restart local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v8    # "root":Ljava/io/File;
    .restart local v9    # "rootPath":Ljava/lang/String;
    :catch_8
    move-exception v2

    move-object v5, v6

    .end local v6    # "inputStream":Ljava/io/InputStream;
    .restart local v5    # "inputStream":Ljava/io/InputStream;
    goto/16 :goto_1
.end method

.method private static writeFingerprint(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 6
    .param p0, "fingerprint"    # Ljava/lang/String;
    .param p1, "baseAssetPath"    # Ljava/lang/String;

    .prologue
    .line 317
    const/4 v1, 0x0

    .line 318
    .local v1, "out":Ljava/io/OutputStream;
    const/4 v3, 0x0

    .line 321
    .local v3, "success":Z
    :try_start_0
    new-instance v2, Ljava/io/FileOutputStream;

    new-instance v4, Ljava/io/File;

    sget-object v5, Lcom/native/client/XAPKManager;->FINGERPRINT_FILENAME:Ljava/lang/String;

    invoke-direct {v4, p1, v5}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {v2, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 322
    .end local v1    # "out":Ljava/io/OutputStream;
    .local v2, "out":Ljava/io/OutputStream;
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/io/OutputStream;->write([B)V

    .line 323
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 324
    const/4 v3, 0x1

    .line 333
    if-eqz v2, :cond_2

    .line 335
    :try_start_2
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    move-object v1, v2

    .line 338
    .end local v2    # "out":Ljava/io/OutputStream;
    .restart local v1    # "out":Ljava/io/OutputStream;
    :cond_0
    :goto_0
    return v3

    .line 335
    .end local v1    # "out":Ljava/io/OutputStream;
    .restart local v2    # "out":Ljava/io/OutputStream;
    :catch_0
    move-exception v0

    .local v0, "e":Ljava/lang/Exception;
    const/4 v3, 0x0

    move-object v1, v2

    .end local v2    # "out":Ljava/io/OutputStream;
    .restart local v1    # "out":Ljava/io/OutputStream;
    goto :goto_0

    .line 326
    .end local v0    # "e":Ljava/lang/Exception;
    :catch_1
    move-exception v0

    .line 328
    .restart local v0    # "e":Ljava/lang/Exception;
    :goto_1
    :try_start_3
    sget-object v4, Lcom/native/client/XAPKManager;->TAG:Ljava/lang/String;

    const-string v5, "Unable to write extracted asset fingerprint"

    invoke-static {v4, v5, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 329
    const-string v4, "OBB_FINGERPRINT_WRITE_FAILED"

    invoke-static {v4, v0}, Lcom/native/client/StartupDiagnostics;->recordException(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 333
    if-eqz v1, :cond_0

    .line 335
    :try_start_4
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_0

    :catch_2
    move-exception v0

    const/4 v3, 0x0

    goto :goto_0

    .line 333
    .end local v0    # "e":Ljava/lang/Exception;
    :catchall_0
    move-exception v4

    :goto_2
    if-eqz v1, :cond_1

    .line 335
    :try_start_5
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    .line 337
    :cond_1
    :goto_3
    throw v4

    .line 335
    :catch_3
    move-exception v0

    .restart local v0    # "e":Ljava/lang/Exception;
    const/4 v3, 0x0

    goto :goto_3

    .line 333
    .end local v0    # "e":Ljava/lang/Exception;
    .end local v1    # "out":Ljava/io/OutputStream;
    .restart local v2    # "out":Ljava/io/OutputStream;
    :catchall_1
    move-exception v4

    move-object v1, v2

    .end local v2    # "out":Ljava/io/OutputStream;
    .restart local v1    # "out":Ljava/io/OutputStream;
    goto :goto_2

    .line 326
    .end local v1    # "out":Ljava/io/OutputStream;
    .restart local v2    # "out":Ljava/io/OutputStream;
    :catch_4
    move-exception v0

    move-object v1, v2

    .end local v2    # "out":Ljava/io/OutputStream;
    .restart local v1    # "out":Ljava/io/OutputStream;
    goto :goto_1

    .end local v1    # "out":Ljava/io/OutputStream;
    .restart local v2    # "out":Ljava/io/OutputStream;
    :cond_2
    move-object v1, v2

    .end local v2    # "out":Ljava/io/OutputStream;
    .restart local v1    # "out":Ljava/io/OutputStream;
    goto :goto_0
.end method
