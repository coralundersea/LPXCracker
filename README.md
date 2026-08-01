# LPXCracker
[Discord](https://discord.gg/RjUmpTMAx8)<br/><br/>
A non-backdoor LPX crack<br/>
You can download the crack from release page.<br/><br/>
If you are worried about the possibility of getting infected by backdoor, you can download the latest version of LPX(which has verification) and put it in libs/LPX.jar and then build this project yourself.
![show](./screenshots/show.png)
# **Building**

Building requires JDK 17 or newer. Make sure `libs/LPX.jar`, `libs/asm-9.7.1.jar`, and `libs/PaperSpigot-1.8.8.jar` are present, then run:

```shell
./gradlew clean build
```

The ready-to-use plugin will be written to `build/libs/LPX-Cracked.jar`.

# **How to Use**

1. download the crack from release page
2. put it in the 'plugins' dir
3. add a jvm argument (if your java version is higher than 1.8) `--add-opens=java.base/java.lang=ALL-UNNAMED`
4. Run the server!

# **Does it have any backdoors?**
As long as LPX doesn't have one, it doesn't.
