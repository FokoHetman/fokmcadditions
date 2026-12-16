{
  
  description = "A dev environment for java";

  inputs = {
    nixpkgs.url = "github:nixos/nixpkgs/nixos-unstable";
    flake-utils.url = "github:numtide/flake-utils";
  };

  outputs = {
    self,
    nixpkgs,
    flake-utils,
  }: flake-utils.lib.eachDefaultSystem (system: 
    let
      pkgs = import nixpkgs {
        system = "${system}";
      };
    idea-community = let
          fetch-plugin = { name, version, url, hash ? "sha256:" + pkgs.lib.fakeSha256 }: pkgs.stdenvNoCC.mkDerivation {
            inherit name version;
            src = pkgs.fetchurl {
              inherit url hash;
            };
            dontUnpack = true;
            installPhase = ''
              mkdir -p $out
              cp $src $out
            '';
          };
        in /*pkgs.jetbrains.plugins.addPlugins */pkgs.jetbrains.idea-oss /*[
          "nixidea"
            #(fetch-plugin {
            #  name = "minecraft-development";
            #  version = "1.7.5";
            #  url = https://downloads.marketplace.jetbrains.com/files/8327/527990/Minecraft_Development-2024.1-1.7.5.zip;
            #  hash = sha256:9C34GX+bj5v2j7svF47boz7/uVIkWJuLyuXlAhV4TZI=;
            #})
        ]*/;
    in {
      packages.default = idea-community;
      devShells.default = pkgs.mkShell {
        buildInputs = with pkgs; [
          idea-community
          bashInteractive
          gh
          git
          gradle
          jdk21
          nix
          stgit
        ];
        shellHook = ''
          export LD_LIBRARY_PATH="''${LD_LIBRARY_PATH}''${LD_LIBRARY_PATH:+:}${pkgs.libglvnd}/lib"
        '';
      };
      });
}
