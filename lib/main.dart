import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Flutter Demo',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.deepPurple),
        useMaterial3: true,
      ),
      home: IconSwitchPage(),
    );
  }
}

class IconSwitchPage extends StatelessWidget {
  static const platform = MethodChannel('app.icon.switch');

  Future<void> switchIcon(String enable, String disable) async {
    try {
      await platform.invokeMethod('switchIcon', {
        'enable': enable,
        'disable': disable,
      });
    } on PlatformException catch (e) {
      print("Failed to switch icon: '${e.message}'.");
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: Text("Switch Launcher Icon")),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            ElevatedButton(
              onPressed: () => switchIcon(".LauncherDefault", ".LauncherAlt"),
              child: Text("Default Icon"),
            ),
            ElevatedButton(
              onPressed: () => switchIcon(".LauncherAlt", ".LauncherDefault"),
              child: Text("Alt Icon"),
            ),
          ],
        ),
      ),
    );
  }
}
