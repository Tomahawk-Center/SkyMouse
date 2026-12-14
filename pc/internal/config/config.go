package config

import (
	"errors"
	"io"

	"gopkg.in/yaml.v3"
)

type Config struct {
	ServerIp string `yaml:"server_ip"`
	TcpPort  int    `yaml:"tcp_port"`
}

func LoadConfig(r io.Reader) (*Config, error) {
	var cfg Config
	setDefaults(&cfg)

	decoder := yaml.NewDecoder(r)
	err := decoder.Decode(&cfg)
	if err != nil {
		return nil, err
	}

	err = validate(&cfg)
	if err != nil {
		return nil, errors.New("config validation failed: " + err.Error())
	}

	return &cfg, nil
}

func DefaultConfig() (*Config, error) {
	var cfg Config

	setDefaults(&cfg)

	err := validate(&cfg)
	if err != nil {
		return nil, errors.New("config validation failed: " + err.Error())
	}

	return &cfg, nil
}

func setDefaults(cfg *Config) {
	if cfg.TcpPort == 0 {
		cfg.TcpPort = 10_000
	}
}

func validate(cfg *Config) error {
	// cfg.ServerIp may be "", it's ok
	if cfg.TcpPort < 1024 || cfg.TcpPort > 49151 {
		return errors.New("tcp_port must be between 1024 and 49151")
	}

	return nil
}
